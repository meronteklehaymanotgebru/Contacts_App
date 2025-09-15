package com.eveggies.contactapp.repository

import androidx.lifecycle.LiveData
import com.eveggies.contactapp.ContactsApp
import com.eveggies.contactapp.model.Contact
import com.eveggies.contactapp.viewmodel.ContactsDatabase

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ContactsRepository {
    private val database = ContactsDatabase.getDatabase(ContactsApp.appContext)
//    private val dao = database.contactsDao()

    suspend fun saveContact(contact: Contact) {
        withContext(Dispatchers.IO) {
            database.contactsDao().insertContact(contact)
        }
    }
    fun getAllContacts(): LiveData<List<Contact>>{
        return database.contactsDao().getAllContacts()
    }

    fun getContactById(contactId:Int): LiveData<Contact>{
        return database.contactsDao().getContactById(contactId)
    }
}
//get contacts and get contacts by id are not suspend because livedata by itself is asynch