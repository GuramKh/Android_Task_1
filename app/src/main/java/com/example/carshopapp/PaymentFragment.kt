package com.example.carshopapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.text.NumberFormat
import java.util.Locale

// Fragment 2: Shows payment details, shipping options, and final total
class PaymentFragment : Fragment() {

    private var isExpressSelected = false       // Tracks which shipping option is selected
    private var discountedPrice = 0.0           // Price after 5% discount applied
    private val expressShippingCost = 1700.0    // Extra cost for Express shipping

    // Loads the payment layout onto the screen
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_payment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ── Step 1: Receive data sent from ShopFragment via Bundle ──
        val carName = arguments?.getString("CAR_NAME") ?: "Unknown Car"
        val originalPrice = arguments?.getDouble("CAR_PRICE") ?: 0.0
        val carImage = arguments?.getInt("CAR_IMAGE") ?: R.drawable.cls

        // ── Step 2: Apply 5% discount (multiply by 0.95) ──
        discountedPrice = originalPrice * 0.95

        // ── Step 3: Find all views ──
        val tvCarName = view.findViewById<TextView>(R.id.tv_car_name)
        val tvDiscountedPrice = view.findViewById<TextView>(R.id.tv_discounted_price)
        val tvTotal = view.findViewById<TextView>(R.id.tv_total)
        val ivCarImage = view.findViewById<ImageView>(R.id.iv_car_image)
        val rowStandard = view.findViewById<View>(R.id.row_standard)
        val rowExpress = view.findViewById<View>(R.id.row_express)
        val rbStandard = view.findViewById<RadioButton>(R.id.rb_standard)
        val rbExpress = view.findViewById<RadioButton>(R.id.rb_express)
        val btnPay = view.findViewById<Button>(R.id.btn_pay)

        // ── Step 4: Display received data ──
        tvCarName.text = carName
        tvDiscountedPrice.text = formatPrice(discountedPrice)
        ivCarImage.setImageResource(carImage) // Show the correct car image

        // Show initial total (Standard is default — no extra charge)
        updateTotal(tvTotal)

        // ── Step 5: Standard shipping selected ──
        rowStandard.setOnClickListener {
            isExpressSelected = false
            rbStandard.isChecked = true
            rbExpress.isChecked = false
            updateTotal(tvTotal) // Recalculate without express fee
        }

        // ── Step 6: Express shipping selected ──
        rowExpress.setOnClickListener {
            isExpressSelected = true
            rbExpress.isChecked = true
            rbStandard.isChecked = false
            updateTotal(tvTotal) // Recalculate with $1,700 added
        }

        // ── Step 7: Pay button → navigate to DoneFragment ──
        btnPay.setOnClickListener {
            val doneFragment = DoneFragment()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, doneFragment)
                .addToBackStack(null)
                .commit()
        }
    }

    // Recalculates total based on selected shipping and updates the TextView
    private fun updateTotal(tvTotal: TextView) {
        val total = if (isExpressSelected) {
            discountedPrice + expressShippingCost  // Add $1,700 for Express
        } else {
            discountedPrice  // Standard: no extra charge
        }
        tvTotal.text = formatPrice(total)
    }

    // Formats a number like 2850000.0 → " $2,850,000"
    private fun formatPrice(amount: Double): String {
        val formatter = NumberFormat.getNumberInstance(Locale.US)
        return " $${formatter.format(amount.toLong())}"
    }
}
