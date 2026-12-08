package com.lohit_co.medify.ui.mainFragments.home.appointment_booking

import android.app.Application
import com.lohit_co.medify.base.BaseViewModel
import com.lohit_co.medify.model.User

class DoctorDetailsViewModel(application: Application) : BaseViewModel(application) {

    private var doctor: User = User()

    fun initDoctor(doctorDetails: User) {
        doctor = doctorDetails
    }

    fun getDoctor(): User {
        return doctor
    }

}
