package com.example.carshopapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

// Fragment 1: Shows the car list for the user to pick from
class ShopFragment : Fragment() {

    // Loads the shop layout onto the screen
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_shop, container, false)
    }

    // Runs after layout is ready — sets up click listeners on each car card
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find each car card by its ID from fragment_shop.xml
        val cardKoenigsegg = view.findViewById<View>(R.id.card_koenigsegg)
        val cardMercedes = view.findViewById<View>(R.id.card_mercedes)
        val cardPorsche = view.findViewById<View>(R.id.card_porsche)
        val cardFerrari = view.findViewById<View>(R.id.card_ferrari)

        // On click: send car name, price AND image to PaymentFragment
        cardKoenigsegg.setOnClickListener {
            openPayment("Koenigsegg Regera", 3000000.0, R.drawable.koenigsegg)
        }

        cardMercedes.setOnClickListener {
            openPayment("Mercedes-Benz CLS-63 AMG", 50000.0, R.drawable.cls)
        }

        cardPorsche.setOnClickListener {
            openPayment("Porsche 911 GT3 RS", 223000.0, R.drawable.porsche)
        }

        cardFerrari.setOnClickListener {
            openPayment("Ferrari Enzo", 4000000.0, R.drawable.enzo)
        }
    }

    // Packages car data into a Bundle and navigates to PaymentFragment
    private fun openPayment(carName: String, carPrice: Double, carImage: Int) {

        val paymentFragment = PaymentFragment()

        // Bundle = data package sent to the next fragment
        val bundle = Bundle()
        bundle.putString("CAR_NAME", carName)       // Car name
        bundle.putDouble("CAR_PRICE", carPrice)     // Car price
        bundle.putInt("CAR_IMAGE", carImage)         // Car image resource

        paymentFragment.arguments = bundle

        // Navigate to PaymentFragment, allow Back to return here
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, paymentFragment)
            .addToBackStack(null)
            .commit()
    }
}
