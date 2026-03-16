package com.lang.service;

import com.lang.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findall();

    void deleteByid(Integer id);

    void add(Dept dept);

    Dept getDeptById(Integer id);

    void update(Dept dept);
}
