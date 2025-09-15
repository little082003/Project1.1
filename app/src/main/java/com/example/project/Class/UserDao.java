package com.example.project.Class;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(UserEntity user);

    // ✅ Login
    // Corrected: Use :email and :password to reference the method parameters
    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    UserEntity login(String email, String password);

    // ✅ Signup
    // Corrected: Use :email to reference the email parameter
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity findByEmail(String email);

    // ✅ ดึง users ทั้งหมด
    @Query("SELECT * FROM users")
    List<UserEntity> getAllUsers();

    // ✅ ลบ user ตาม email
    // Corrected: Use :email to reference the email parameter
    @Query("DELETE FROM users WHERE email = :email")
    void deleteByEmail(String email);

    // ✅ ลบ user ทั้งหมด
    @Query("DELETE FROM users")
    void deleteAllUsers();


    // ✅ อัปเดต user
    // Corrected: Reference all method parameters
    @Query("UPDATE users SET username = :username, password = :password WHERE email = :email")
    void updateUser(String username, String password, String email);

    // ✅ อัปเดต email
    // Corrected: Reference both oldEmail and newEmail parameters
    @Query("UPDATE users SET email = :newEmail WHERE email = :oldEmail")
    void updateEmail(String oldEmail, String newEmail);

    // ✅ อัปเดต password
    // Corrected: Reference both email and newPassword parameters
    @Query("UPDATE users SET password = :newPassword WHERE email = :email")
    void updatePassword(String email, String newPassword);

    // ✅ อัปเดต username
    // Corrected: Reference both email and newUsername parameters
    @Query("UPDATE users SET username = :newUsername WHERE email = :email")
    void updateUsername(String email, String newUsername);
}