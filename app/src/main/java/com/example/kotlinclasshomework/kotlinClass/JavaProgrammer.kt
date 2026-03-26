package com.example.kotlinclasshomework.kotlinClass

class JavaProgrammer : Employee() {
    override fun haveLunch() {
        super.haveLunch()
        println("После обеда ещё почилю")
    }

    override fun goHome() {
        println("Работаю из дома")
    }

}