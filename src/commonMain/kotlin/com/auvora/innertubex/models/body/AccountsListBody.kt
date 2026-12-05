package com.auvora.innertubex.models.body

import com.auvora.innertubex.models.Context
import kotlinx.serialization.Serializable

@Serializable
internal data class AccountsListBody(
    val context: Context,
    val requestType: String,
    val callCircumstance: String,
)
