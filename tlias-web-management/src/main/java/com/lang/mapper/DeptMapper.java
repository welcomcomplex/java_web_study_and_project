package com.lang.mapper;

import com.lang.pojo.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Mapper
public interface DeptMapper {


    @Select("select id, name, create_time createTime, update_time updateTime from dept order by update_time desc ")
    List<Dept> findall();

    @Delete("delete from dept where id = #{id}")
    void deleteByid(Integer id);

    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    void add(Dept dept);
    @Select("select * from dept where id = #{id}")
    Dept getDeptById(Integer id);

    @Insert("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
