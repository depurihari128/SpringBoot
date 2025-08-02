package com.data.Dao;

import com.data.Entity.Student;

public interface StudentDao {
     void save (Student theStudent);
     Student findById(Integer id);
}
