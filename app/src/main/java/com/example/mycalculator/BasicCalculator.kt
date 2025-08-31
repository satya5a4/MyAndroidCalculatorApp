package com.example.mycalculator

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import android.content.Context
import android.graphics.Canvas
import android.widget.Button
import androidx.navigation.fragment.findNavController
import com.example.mycalculator.databinding.BasicCalculatorBinding
import kotlin.math.absoluteValue
import androidx.appcompat.app.AlertDialog

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class BasicCalculator : Fragment() {


    @Override
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.basic_calculator)
    }

    private fun setContentView(basicCalculator: Int) {

    }

    private var _binding: BasicCalculatorBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
             inflater: LayoutInflater, container: ViewGroup?,
             savedInstanceState: Bundle?
    ): View {
        _binding = BasicCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var message ="Welcome to Basic Calculator"
        val toast = Toast.makeText(requireActivity(),message,Toast.LENGTH_SHORT).show()

        binding.buttonSecond.setOnClickListener {
            findNavController().navigate(R.id.action_BasicCalc_to_HomePage)
        }
        binding.buttonThree.setOnClickListener {
            findNavController().navigate(R.id.action_BasicCalc_to_scientificCalculator)
        }

            binding.radioPirates.setOnClickListener{
                // var r1 = binding.radioPirates.text.toString()

                var r1 = "Enter first input value"
                val toastr1=Toast.makeText(requireActivity(),r1,Toast.LENGTH_SHORT,)
                toastr1.show()

                /*var cbtnID =     binding.RGroup1.checkedRadioButtonId.toString()
                val tstr2 = Toast.makeText(requireActivity(),cbtnID,Toast.LENGTH_SHORT)
                tstr2.show()*/

                binding.Etext1.requestFocus()

                //Enter 0

                binding.B0.setOnClickListener{
                    var b0 = binding.B0.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b0)
                    //val toastb1 = Toast.makeText(requireActivity(),b0,Toast.LENGTH_SHORT)
                    //toastb1.show()
                }

                //Enter 1

                binding.B1.setOnClickListener{
                    var b1 = binding.B1.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b1)

                }

                //Enter 2

                binding.B2.setOnClickListener{
                    var b2 = binding.B2.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b2)

                }

                //Enter 3

                binding.B3.setOnClickListener{
                    var b3 = binding.B3.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b3)

                }

                //Enter 4

                binding.B4.setOnClickListener{
                    var b4 = binding.B4.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b4)

                }

                //Enter 5

                binding.B5.setOnClickListener{
                    var b5 = binding.B5.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b5)

                }

                //Enter 6

                binding.B6.setOnClickListener{
                    var b6 = binding.B6.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b6)

                }

                //Enter 7

                binding.B7.setOnClickListener{
                    var b7 = binding.B7.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b7)

                }

                //Enter 8

                binding.B8.setOnClickListener{
                    var b8 = binding.B8.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b8)

                }

                //Enter 9

                binding.B9.setOnClickListener{
                    var b9 = binding.B9.text.toString()
                    val nametext = binding.Etext1.text
                    nametext.insert(nametext.length,b9)

                }
            }

        
            binding.radioNinjas.setOnClickListener{
                // var r1 = binding.radioPirates.text.toString()
                binding.Etext1.performClick()
                var r1 = "Enter Second input value"
                val toastr1=Toast.makeText(requireActivity(),r1,Toast.LENGTH_SHORT,)
                toastr1.show()

                /*var cbtnID =     binding.RGroup1.checkedRadioButtonId.toString()
                val tstr2 = Toast.makeText(requireActivity(),cbtnID,Toast.LENGTH_SHORT)
                tstr2.show()*/

                binding.Etext2.requestFocus()


                //Enter 0

                binding.B0.setOnClickListener{
                    var b0 = binding.B0.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b0)

                }

                //Enter 1

                binding.B1.setOnClickListener{
                    var b1 = binding.B1.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b1)

                }

                //Enter 2

                binding.B2.setOnClickListener{
                    var b2 = binding.B2.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b2)

                }

                //Enter 3

                binding.B3.setOnClickListener{
                    var b3 = binding.B3.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b3)

                }

                //Enter 4

                binding.B4.setOnClickListener{
                    var b4 = binding.B4.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b4)

                }

                //Enter 5

                binding.B5.setOnClickListener{
                    var b5 = binding.B5.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b5)

                }

                //Enter 6

                binding.B6.setOnClickListener{
                    var b6 = binding.B6.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b6)

                }

                //Enter 7

                binding.B7.setOnClickListener{
                    var b7 = binding.B7.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b7)

                }

                //Enter 8

                binding.B8.setOnClickListener{
                    var b8 = binding.B8.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b8)

                }

                //Enter 9

                binding.B9.setOnClickListener{
                    var b9 = binding.B9.text.toString()
                    val nametext = binding.Etext2.text
                    nametext.insert(nametext.length,b9)
                }

            }

        binding.BAdd.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()

            if (v1.isEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"Both input values cannot be blank",Toast.LENGTH_SHORT)
                t2.show()
            }
            else if (v1.isEmpty() and v2.isNotEmpty())
            {
                val sum = v2.toFloat() + 0
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,sum.toString())

            }else if(v1.isNotEmpty() and v2.isEmpty())
            {
                val sum = v1.toFloat() + 0
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,sum.toString())

            }else
            {
                val sum = v1.toFloat() + v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,sum.toString())
            }


        }



        binding.BMinus.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()

            if (v1.isEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"Both input values cannot be blank",Toast.LENGTH_SHORT)
                t2.show()
            }
            else if (v1.isEmpty() and v2.isNotEmpty())
            {
                val minus = 0 - v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,minus.toString())

            }else if(v1.isNotEmpty() and v2.isEmpty())
            {
                val minus = v1.toFloat() - 0
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,minus.toString())

            }else
            {
                val minus = v1.toFloat() - v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,minus.toString())
            }
        }

        binding.BDiv.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()

            if (v1.isEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"Both input values cannot be blank",Toast.LENGTH_SHORT)
                t2.show()
            }
            else if (v1.isEmpty() and v2.isNotEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"first input value cannot be empty",Toast.LENGTH_SHORT)
                t2.show()

            }else if(v1.isNotEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"second input value cannot be empty",Toast.LENGTH_SHORT)
                t2.show()
            }else
            {
                val div = v1.toFloat() / v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,div.toString())
            }
        }

        binding.Bmod.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()

            if (v1.isEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"Both input values cannot be blank",Toast.LENGTH_SHORT)
                t2.show()
            }
            else if (v1.isEmpty() and v2.isNotEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"first input value cannot be empty",Toast.LENGTH_SHORT)
                t2.show()

            }else if(v1.isNotEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"second input value cannot be empty",Toast.LENGTH_SHORT)
                t2.show()
            }else
            {
                val mdiv = v1.toFloat() % v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,mdiv.toString())
            }
        }

        binding.BMul.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()

            if (v1.isEmpty() and v2.isEmpty())
            {
                    val t2 = Toast.makeText(requireActivity(),"Both input values cannot be blank",Toast.LENGTH_SHORT)
                    t2.show()
            }
            else if (v1.isEmpty() and v2.isNotEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"first input value cannot be empty",Toast.LENGTH_SHORT)
                t2.show()

            }else if(v1.isNotEmpty() and v2.isEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"second input value cannot be empty",Toast.LENGTH_SHORT)
                t2.show()
            }else
            {
                val mul = v1.toFloat() * v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,mul.toString())
            }
        }

        binding.buttonSqr.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()


            if (v1.isNotEmpty() and v2.isEmpty())
            {
                val sqr = v1.toFloat() * v1.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,sqr.toString())
            }
            else if(v2.isNotEmpty() and v1.isEmpty())
            {
                val sqr = v2.toFloat() * v2.toFloat()
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,sqr.toString())
            }
            else if(v1.isNotEmpty() and v2.isNotEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"Enter only one input value",Toast.LENGTH_SHORT)
                t2.show()
            }
            else
            {
                val t2 = Toast.makeText(requireActivity(),"Enter one input value",Toast.LENGTH_SHORT)
                t2.show()
            }
        }

        binding.buttonSqrt.setOnClickListener(){
            val v1 = binding.Etext1.text.toString()
            val v2 = binding.Etext2.text.toString()
            var pnum = 1;
            var ctr = 0;

            if (v1.isNotEmpty() and v2.isEmpty())
            {
                var res = v1.toInt();
                while (res !=0)
                {
                    res  = res.toInt()-pnum.toInt();
                    pnum = pnum + 2;
                    ctr = ctr+1;
                }
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,ctr.toString())

            }
            else if(v2.isNotEmpty() and v1.isEmpty())
            {
                var res = v2.toInt();
                while (res !=0)
                {
                    res  = res.toInt()-pnum.toInt();
                    pnum = pnum + 2;
                    ctr = ctr+1;
                }
                binding.Etext3.text.clear()
                binding.Etext3.text.insert(0,ctr.toString())
            }
            else if(v1.isNotEmpty() and v2.isNotEmpty())
            {
                val t2 = Toast.makeText(requireActivity(),"Enter only one input value",Toast.LENGTH_SHORT)
                t2.show()
            }
            else
            {
                val t2 = Toast.makeText(requireActivity(),"Enter one input value",Toast.LENGTH_SHORT)
                t2.show()
            }
        }


        binding.BClear.setOnClickListener{
            binding.Etext1.text.clear()
            binding.Etext2.text.clear()
            binding.Etext3.text.clear()
        }
        binding.BAllClear.setOnClickListener(){
            binding.Etext1.text.clear()
            binding.Etext2.text.clear()
            binding.Etext3.text.clear()
            binding.RGroup1.clearCheck()
            binding.Etext1.clearFocus()
            binding.Etext2.clearFocus()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}