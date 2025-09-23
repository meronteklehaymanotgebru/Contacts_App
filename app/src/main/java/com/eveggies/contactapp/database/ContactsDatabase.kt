package com.eveggies.contactapp.viewmodel
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.eveggies.contactapp.database.ContactsDao
import com.eveggies.contactapp.model.Contact


@Database(entities = [Contact::class], version = 1)
abstract class ContactsDatabase : RoomDatabase() {

    abstract fun contactsDao(): ContactsDao

    companion object {
        private var database: ContactsDatabase? = null

        fun getDatabase(context: Context): ContactsDatabase {
            if (database == null) {
                database = Room
                    .databaseBuilder(context, ContactsDatabase::class.java, "contactsDb")
                    .fallbackToDestructiveMigration(false)
                    .build()
            }
            return database as ContactsDatabase
//            we could also use database !!
        }
    }
}










//
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.eveggies.contactapp.model.Contact
//import com.eveggies.contactapp.repository.ContactsRepository
//import kotlinx.coroutines.launch
//
//class ContactsViewModel : ViewModel() {
//    val contacts = MutableLiveData<List<Contact>>()
//    private val repo = ContactsRepository()
//
//    fun getContacts() {
//        repo.getContacts().observeForever { contactList ->
//            contacts.value = contactList
//        }
//    }
//
//    fun saveContact(contact: Contact) {
//        viewModelScope.launch {
//            repo.saveContact(contact)
//        }
//    }
//
//    // Optional: expose getContactById
//    fun getContactById(contactId: Int) = repo.getContactById(contactId)
//}