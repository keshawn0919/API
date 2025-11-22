package com.example.randompet

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import okhttp3.Headers

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.pokemonButton)
        setupButton(button)
    }

    private fun fetchPokemon() {
        val client = AsyncHttpClient()

        val randomId = (1..898).random()
        val apiUrl = "https://pokeapi.co/api/v2/pokemon/$randomId"

        client[apiUrl, object : JsonHttpResponseHandler() {

            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                val pokemonName = json.jsonObject.getString("name")
                val pokemonSprite = json.jsonObject
                    .getJSONObject("sprites")
                    .getString("front_default")

                val imageView = findViewById<ImageView>(R.id.pokemonImage)
                val nameView = findViewById<TextView>(R.id.pokemonName)

                nameView.text = pokemonName.replaceFirstChar { it.uppercase() }

                Glide.with(this@MainActivity)
                    .load(pokemonSprite)
                    .fitCenter()
                    .into(imageView)
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                errorResponse: String,
                throwable: Throwable?
            ) {
                Log.d("PokemonError", errorResponse)
            }
        }]
    }

    private fun fetchPokemonAlternate() {
        val client = AsyncHttpClient()

        val randomId = (1..898).random()
        val apiUrl = "https://pokeapi.co/api/v2/pokemon/$randomId"

        client[apiUrl, object : JsonHttpResponseHandler() {

            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                val pokemonName = json.jsonObject.getString("name")
                val pokemonSprite = json.jsonObject
                    .getJSONObject("sprites")
                    .getString("front_default")

                val imageView = findViewById<ImageView>(R.id.pokemonImage)
                val nameView = findViewById<TextView>(R.id.pokemonName)

                nameView.text = pokemonName.replaceFirstChar { it.uppercase() }

                Glide.with(this@MainActivity)
                    .load(pokemonSprite)
                    .fitCenter()
                    .into(imageView)
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                errorResponse: String,
                throwable: Throwable?
            ) {
                Log.d("PokemonError", errorResponse)
            }
        }]
    }

    private fun setupButton(button: Button) {
        button.setOnClickListener {
            val randomNumber = (0..1).random()

            if (randomNumber == 0) {
                fetchPokemon()
            } else {
                fetchPokemonAlternate()
            }
        }
    }
}
