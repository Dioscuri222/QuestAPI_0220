@file:OptIn(InternalSerializationApi::class)
package com.example.apidb.viewmodel

import com.example.apidb.modeldata.DataSiswa
import kotlinx.serialization.InternalSerializationApi

sealed interface StatusUIDetail {
    data class Success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail

}