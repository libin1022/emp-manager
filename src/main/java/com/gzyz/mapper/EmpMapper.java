package com.gzyz.mapper;

import com.gzyz.pojo.Emp;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface EmpMapper {
    //基础CRUD
    Emp findById(Integer empno);
    List<Emp> findAll();
    int insert(Emp emp);
    int update(Emp emp);
    int delete(Integer empno);
    //动态查询(多条件)
    List<Emp> findByCondition(Map<String,Object> params);
    //动态更新
    int dynamicUpdate(Emp emp);
    //批量操作
    int batchInsert(List<Emp> list);
    int batchDelete(List<Integer> empnos);
    //统计查询
    int countByDept(Integer deptno);
    Double avgSalByDept(Integer deptno);
    List<Map<String,Object>> groupByDept();
    //分页查询
    List<Emp> findByPage(@Param("offset") int offset,@Param("size") int size);
    //关联查询
    List<Emp> findWithDept();
}
