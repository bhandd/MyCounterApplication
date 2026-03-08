package com.example.mycounterapplication.ui.counter

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface CounterViewModel {
    val counter: StateFlow<Int>

    fun reset()
    fun increaseCounter()
    fun decreaseCounter()
}

class CounterViewmodelImpl() : ViewModel(), CounterViewModel{

    private val _counter = MutableStateFlow(0)
    override val counter: StateFlow<Int>
        get() = _counter.asStateFlow()

    override fun reset() {
       _counter.value = 0
    }

    override fun increaseCounter() {
        _counter.value+=1
    }

    override fun decreaseCounter() {
        _counter.value-=1
    }


}

class FakeCounterVM() : CounterViewModel {
    override val counter: StateFlow<Int>
        get() = MutableStateFlow(0).asStateFlow()

    override fun reset() {

    }

    override fun increaseCounter() {

    }

    override fun decreaseCounter() {

    }

}