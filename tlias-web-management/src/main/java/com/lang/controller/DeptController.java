package com.lang.controller;

import com.lang.pojo.Dept;
import com.lang.pojo.Result;
import com.lang.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/dept")
@RestController
public class DeptController {

    /*private static final Logger log = LoggerFactory.getLogger(DeptController.class);*/

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list() {
        log.info("查询部门信息");
        List<Dept> deptlist = deptService.findall();
        return Result.success(deptlist);
    }

    @DeleteMapping
    public Result delete( Integer id){
        log.info("根据ID删除部门：{}" + id);
        deptService.deleteByid(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加部门：{}" + dept);
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getDeptById(@PathVariable Integer id){
        System.out.println("根据id查询：" + id);
        Dept dept = deptService.getDeptById(id);
        return Result.success(dept);}

    @PutMapping
    public Result update(@RequestBody Dept dept) {
        System.out.println("更新部门：" + dept);
        deptService.update(dept);
        return Result.success();
    }
}
