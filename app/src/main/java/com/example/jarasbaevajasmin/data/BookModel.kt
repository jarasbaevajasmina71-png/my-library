package com.example.jarasbaevajasmin.data

import com.google.gson.annotations.SerializedName

data class OpenLibraryResponse(
    @SerializedName("docs") val docs: List<BookDoc>
)

data class BookDoc(
    @SerializedName("title") val title: String?,
    @SerializedName("author_name") val authorName: List<String>?,
    @SerializedName("cover_i") val coverId: Int?
) {
    val authorString: String
        get() = authorName?.joinToString(", ") ?: "Noma'lum muallif"

    val coverUrl: String?
        get() = coverId?.let { "https://covers.openlibrary.org/b/id/$it-M.jpg" }
}
