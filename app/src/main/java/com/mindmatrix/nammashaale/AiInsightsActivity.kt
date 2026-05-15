package com.mindmatrix.nammashaale

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.ai.client.generativeai.GenerativeModel
import com.mindmatrix.nammashaale.database.AssetDatabase
import com.mindmatrix.nammashaale.databinding.ActivityAiInsightsBinding
import kotlinx.coroutines.launch

class AiInsightsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAiInsightsBinding
    private lateinit var database: AssetDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityAiInsightsBinding.inflate(layoutInflater)

        setContentView(binding.root)

        database =
            AssetDatabase.getDatabase(this)

        binding.btnGenerateInsights.setOnClickListener {
            generateInsights()
        }
    }

    private fun generateInsights() {

        lifecycleScope.launch {

            binding.loadingLayout.visibility =
                View.VISIBLE

            binding.tvInsights.visibility =
                View.GONE

            binding.btnGenerateInsights.isEnabled =
                false

            try {

                val totalAssets =
                    database.assetDao()
                        .getTotalAssets()

                val repairAssets =
                    database.assetDao()
                        .getRepairAssets()

                val workingAssets =
                    database.assetDao()
                        .getWorkingAssets()

                val prompt =
                    """
                    Analyze this school inventory professionally.

                    Total Assets: $totalAssets
                    Working Assets: $workingAssets
                    Repair Assets: $repairAssets

                    Provide:
                    1. Inventory observations
                    2. Maintenance suggestions
                    3. Risk assessment
                    4. Professional recommendations
                    """.trimIndent()

                val generativeModel =
                    GenerativeModel(
                        modelName = "gemini-1.5-flash",
                        apiKey = "AIzaSyBjxf2FaRh6CbFrwoDuQRI7-1eNez2DaO0"
                    )

                val response =
                    generativeModel.generateContent(prompt)

                binding.loadingLayout.visibility =
                    View.GONE

                binding.tvInsights.visibility =
                    View.VISIBLE

                binding.tvInsights.text =
                    response.text ?: "No insights generated."

                NotificationUtils.success(
                    binding.root,
                    "AI insights generated successfully"
                )

            } catch (e: Exception) {

                binding.loadingLayout.visibility =
                    View.GONE

                binding.tvInsights.visibility =
                    View.VISIBLE

                binding.tvInsights.text =
                    "AI generation failed:\n${e.message}"

                NotificationUtils.error(
                    binding.root,
                    "AI generation failed"
                )
            }

            binding.btnGenerateInsights.isEnabled =
                true
        }
    }

    override fun finish() {
        super.finish()

        overridePendingTransition(
            R.anim.slide_in_left,
            R.anim.slide_out_right
        )
    }
}