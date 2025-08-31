package com.example.mycalculator

import android.os.Bundle
import android.provider.DocumentsContract.Root
import android.sax.RootElement
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mycalculator.databinding.HomePageBinding
import kotlin.concurrent.thread


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
    class FirstFragment : Fragment() {


    private var _binding: HomePageBinding? = null
    //private val radioGroup: RadioGroup? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!


    override fun onCreateView(

            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?

    ): View {

        var message ="Welcome to Home Page"
        val toast = Toast.makeText(requireActivity(),message, Toast.LENGTH_SHORT).show()
        Thread.sleep(1000)
        Toast.makeText(requireActivity(),message, Toast.LENGTH_SHORT).cancel()


        _binding = HomePageBinding.inflate(inflater, container, false)
        var id: Int = binding.radioBtnGroup.checkedRadioButtonId


        binding.root.findViewById<RadioButton>(R.id.radio_pirates).setOnCheckedChangeListener { buttonView, isChecked ->
            Log.d("RADIO 1", "Pirates is checked: $isChecked")
            if(isChecked){
                binding.buttonFirst.setOnClickListener {
                    findNavController().navigate(R.id.action_HomePage_to_BasicCalc)
                }
            }
       binding.root.findViewById<RadioButton>(R.id.radio_ninjas).setOnCheckedChangeListener { buttonView, isChecked ->
                    Log.d("RADIO 2", "Nnjas is checked: $isChecked")

                    if(isChecked){
                        binding.buttonFirst.setOnClickListener {
                            findNavController().navigate(R.id.action_HomePage_to_scientificCalculator)
                        }
                    }
                }
            }



        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}