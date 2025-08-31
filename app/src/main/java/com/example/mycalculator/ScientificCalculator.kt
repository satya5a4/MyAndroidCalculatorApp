package com.example.mycalculator

import android.os.Bundle
import android.text.Html
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.NonNull
import androidx.navigation.fragment.findNavController
import com.example.mycalculator.databinding.FragmentScientificCalculatorBinding
import java.lang.Math.*;


class ScientificCalculator : Fragment() {
    private var _binding: FragmentScientificCalculatorBinding? = null

    private val binding get() = _binding !!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScientificCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.buttonSqr!!.setText(Html.fromHtml("x<sup>2</sup>", Html.FROM_HTML_MODE_COMPACT));
        binding.buttonCube!!.setText(Html.fromHtml("x<sup>3</sup>", Html.FROM_HTML_MODE_COMPACT));
        var message ="Welcome to Scientific Calculator"
        val toast = Toast.makeText(requireActivity(),message, Toast.LENGTH_SHORT).show()

        binding.buttonHome.setOnClickListener{
            findNavController().navigate(R.id.action_scientificCalculator_to_HomePage)
        }
        binding.buttonBasic.setOnClickListener{
            findNavController().navigate(R.id.action_scientificCalculator_to_BasicCalc)
        }

        binding.Etext1.isEnabled();


    //Trigonometric function : Sin
    binding.buttonSin.setOnClickListener{
        val v1 = binding.Etext1.text.toString()
    if (v1.isEmpty())
    {
        val t2 = Toast.makeText(requireActivity(),"Enter the degree value",Toast.LENGTH_SHORT)
        t2.show()
    }else {
            var sinVal= binding.Etext1.text.toString()
            var result = Math.sin(sinVal.toDouble())
            var trigValue = binding.triResult!!.text
            binding.triResult!!.text.clear()
            trigValue.insert(trigValue.length,result.toString())
          }
        }
    binding.buttonCos.setOnClickListener(){
        val v1 = binding.Etext1.text.toString()
        if (v1.isEmpty())
        {
            val t2 = Toast.makeText(requireActivity(),"Enter the degree value",Toast.LENGTH_SHORT)
            t2.show()
        }else {
            var cosVal=binding.Etext1.text.toString()
            val result = Math.cos(cosVal.toDouble())
            var trigValue = binding.triResult!!.text
            binding.triResult!!.text.clear()
            trigValue.insert(trigValue.length,result.toDouble().toString())
        }
    }
    binding.buttonTan.setOnClickListener(){
        val v1 = binding.Etext1.text.toString()
        if (v1.isEmpty())
        {
            val t2 = Toast.makeText(requireActivity(),"Enter the degree value",Toast.LENGTH_SHORT)
            t2.show()
        }else {
            var tanVal=binding.Etext1.text.toString()
            val result = Math.tan(tanVal.toDouble())
            var trigValue = binding.triResult!!.text
            binding.triResult!!.text.clear()
            trigValue.insert(trigValue.length,result.toDouble().toString())
        }
        }

        binding.buttonCsc!!.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            if (v1.isEmpty()) {
                val t2 = Toast.makeText(requireActivity(),"Enter the degree value",Toast.LENGTH_SHORT)
                t2.show()
            }else {
                var cscVal=binding.Etext1.text.toString()
                val result = Math.sin(cscVal.toDouble())
                var trigValue = binding.triResult!!.text
                binding.triResult!!.text.clear()
                trigValue.insert(trigValue.length,(1/result).toDouble().toString())
            }
        }

    binding.buttonSecant!!.setOnClickListener(){
        val v1 = binding.Etext1.text.toString()
        if (v1.isEmpty())
        {
            val t2 = Toast.makeText(requireActivity(),"Enter the degree value",Toast.LENGTH_SHORT)
            t2.show()
        }else {
            var secantVal=binding.Etext1.text.toString()
            val result = Math.cos(secantVal.toDouble())
            var trigValue = binding.triResult!!.text
            binding.triResult!!.text.clear()
            trigValue.insert(trigValue.length,(1/result).toDouble().toString())
        }
        }
    binding.buttonCot!!.setOnClickListener(){
        val v1 = binding.Etext1.text.toString()
        if (v1.isEmpty())
        {
            val t2 = Toast.makeText(requireActivity(),"Enter the degree value",Toast.LENGTH_SHORT)
            t2.show()
        }else {
            var cotVal=binding.Etext1.text.toString()
            val result = Math.tan(cotVal.toDouble())
            var trigValue = binding.triResult!!.text
            binding.triResult!!.text.clear()
            trigValue.insert(trigValue.length,(1/result).toDouble().toString())
        }
        }
        binding.buttonFact!!.setOnClickListener(){
            fun factorial(n: Int): Long {
                var result = 1L
                for (i in 1..n) {
                    result *= i
                }
                return result

            }
                val factVal=binding.Etext1.text.toString().toInt()
                val result = factorial(factVal.toInt())
                binding.triResult!!.text.clear()
                binding.triResult!!.text.insert(0,result.toString())
        }
        binding.buttonSqr!!.setOnClickListener(){
            var sqrVal=binding.Etext1.text.toString()
            val result = sqrVal.toFloat()*sqrVal.toFloat()
            binding.triResult!!.text.clear()
            binding.triResult!!.text.insert(0,result.toString())
        }

        binding.buttonCube!!.setOnClickListener(){
            var cubeVal=binding.Etext1.text.toString()
            val result = cubeVal.toFloat()*cubeVal.toFloat()*cubeVal.toFloat()
            binding.triResult!!.text.clear()
            binding.triResult!!.text.insert(0,result.toString())
        }
    }

}