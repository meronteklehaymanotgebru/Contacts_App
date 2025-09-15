package com.eveggies.contactapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eveggies.contactapp.model.Contact
import com.eveggies.contactapp.repository.ContactsRepository
import kotlinx.coroutines.launch

class ContactsViewModel: ViewModel() {
    val contactsRepository = ContactsRepository()
    val contactsLiveData = MutableLiveData<List<Contact>>()

    fun saveContact(contact: Contact){
        viewModelScope.launch {
            contactsRepository.saveContact(contact)
        }
    }

    fun getAllContacts(){
        contactsRepository.getAllContacts().observeForever{
            contactsLiveData.value= it
        }
    }

}