package com.example.kotlinclasshomework.kotlinClass

import java.util.logging.Level
import java.util.logging.Logger

open class Employee {

    fun work() {
        Logger.getGlobal().log(Level.INFO, "Усердно работаю")
    }

    open fun haveLunch() {
        println("Иду на обед в 13.00")
    }

    open fun goHome() {
        println("Иду домой в 19.00")
    }
}


class Programmer() : Employee() {
    override fun haveLunch() {
        super.haveLunch()
        println("А потом еще и за кофеечком")
    }
}


class Designer : Employee() {

    override fun haveLunch() {
        println("Иду на обед в 15.00")
    }
}


class Teamlead : Employee() {

    override fun haveLunch() {
        println("Сегодня пропущу обед")
    }
}

// TODO здесь можно создать новый класс, который будет наследоваться от класса Employee. Не забудьте переопределить методы haveLunch() и goHome()

class JavaProgrammer : Employee() {
    override fun haveLunch() {
        super.haveLunch()
        println("После обеда ещё почилю")
    }

    override fun goHome() {
        println("Работаю из дома")
    }

}