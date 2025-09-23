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
    suspend fun updateContactPhoto(contactId: Int, photoUri: String) {
        withContext(Dispatchers.IO) {
            database.contactsDao().updateContactPhoto(contactId, photoUri)
        }
    }

    fun getContacts(): LiveData<List<Contact>> = database.contactsDao().getAllContacts()

    fun getContactById(contactId:Int): LiveData<Contact> = database.contactsDao().getContactById(contactId)

}
//get contacts and get contacts by  to  uid are not suspend because livedata by itself is asynch
//context
//context activity context have short term to update particular ui
//gobal appliation cintext for db