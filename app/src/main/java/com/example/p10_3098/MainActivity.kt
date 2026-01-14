package com.example.p10_3098

import android.os.Bundle
import android.util.Log
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.p10_3098.api.ApiConfig
import com.example.p10_3098.user.UserAdapter
import com.example.p10_3098.user.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: UserAdapter
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvUsers: RecyclerView = findViewById(R.id.rvUsers)
        progressBar = findViewById(R.id.progressBar)

        adapter = UserAdapter(arrayListOf())
        rvUsers.adapter = adapter
        rvUsers.layoutManager = LinearLayoutManager(this)

        // Tampilkan loading saat mulai ambil data
        progressBar.visibility = ProgressBar.VISIBLE

        getDataFromApi()
    }

    private fun getDataFromApi() {
        val client = ApiConfig.getApiService().getListUsers()

        client.enqueue(object : Callback<UserResponse> {

            override fun onResponse(
                call: Call<UserResponse>,
                response: Response<UserResponse>
            ) {
                // Sembunyikan loading
                progressBar.visibility = ProgressBar.GONE

                if (response.isSuccessful) {
                    response.body()?.let {
                        adapter.setData(it.data)
                    }
                } else {
                    Log.e("Main", "onResponse: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                progressBar.visibility = ProgressBar.GONE

                Log.e("Main", "onFailure: ${t.message}")
                Toast.makeText(
                    this@MainActivity,
                    "Gagal koneksi: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}