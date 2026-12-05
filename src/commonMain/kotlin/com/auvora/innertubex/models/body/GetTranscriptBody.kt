package com.auvora.innertubex.models.body

import com.auvora.innertubex.models.Context
import kotlinx.serialization.Serializable

@Serializable
internal data class GetTranscriptBody(
    val context: Context,
    val params: String,
)
