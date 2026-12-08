package com.fantasyidler.repository

import com.fantasyidler.data.db.dao.GlobalStateDao
import com.fantasyidler.data.model.GlobalState
import com.fantasyidler.data.model.GlobalStateKey
import javax.inject.Inject
import javax.inject.Singleton

/** Device-wide Save Viewer link; kept out of [com.fantasyidler.data.model.PlayerFlags] to avoid JVM arity limits. */
@Singleton
class SaveViewerUrlRepository @Inject constructor(
    private val dao: GlobalStateDao,
) {
    suspend fun get(): String = dao.getValue(GlobalStateKey.VIEWER_URL).orEmpty()

    suspend fun set(url: String) {
        dao.setValue(GlobalState(
            key       = GlobalStateKey.VIEWER_URL,
            value     = url.trim(),
            updatedAt = System.currentTimeMillis(),
        ))
    }
}