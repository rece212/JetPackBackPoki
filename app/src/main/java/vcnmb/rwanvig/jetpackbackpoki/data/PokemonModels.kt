package vcnmb.rwanvig.jetpackbackpoki.data

import com.google.gson.annotations.SerializedName

// For the list of Pokémon
data class PokemonListResponse(val results: List<PokemonListItem>)
data class PokemonListItem(val name: String, val url: String)

// For the details of a single Pokémon
data class PokemonDetailResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: PokemonSprites
)
data class PokemonSprites(
    @SerializedName("front_default")
    val frontDefault: String
)