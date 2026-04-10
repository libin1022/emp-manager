package com.gzyz.service;

import com.gzyz.mapper.EmpMapper;
import com.gzyz.pojo.Emp;
import com.gzyz.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmpService {
    //1,查询单个员工
    public Emp findById(Integer empno){
        try(SqlSession sqlSession = MyBatisUtil.getSqlSession()){
            EmpMapper empMapper = sqlSession.getMapper(EmpMapper.class);
            return empMapper.findById(empno);
        }
    }
    //2,查询所有员工
    public List<Emp> findAll(){
        try(SqlSession sqlSession = MyBatisUtil.getSqlSession()){
            EmpMapper empMapper = sqlSession.getMapper(EmpMapper.class);
            return empMapper.findAll();
        }
    }
    //3,添加员工
    public boolean addEmp(Emp emp){
        SqlSession session = MyBatisUtil.getSqlSession();
        try{
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            int rows = mapper.insert(emp);
            session.commit();
            return rows > 0;
        }catch (Exception e){
            session.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }
    //4,修改员工
    public boolean updateEmp(Emp emp){
        SqlSession session = MyBatisUtil.getSqlSession();
        try{
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            int rows = mapper.update(emp);
            session.commit();
            return rows > 0;
        }catch (Exception e){
            session.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }
    //5,删除员工
    public boolean deleteEmp(Integer empno){
        SqlSession session = MyBatisUtil.getSqlSession();
        try{
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            int rows = mapper.delete(empno);
            session.commit();
            return rows > 0;
        }catch (Exception e){
            session.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }
    //6,高级搜索
    public List<Emp> search(String ename,String job,Double minSal,Double maxSal,Integer deptno){
        try(SqlSession session = MyBatisUtil.getSqlSession()){
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            Map<String,Object> params = new HashMap<>();
            params.put("ename",ename);
            params.put("job",job);
            params.put("minSal",minSal);
            params.put("maxSal",maxSal);
            params.put("deptno",deptno);
            return mapper.findByCondition(params);
        }
    }
    //7,分页查询
    public List<Emp> findByPage(int pageNum,int pageSize){
        try(SqlSession session = MyBatisUtil.getSqlSession()){
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            int offset = (pageNum - 1) * pageSize;
            return mapper.findByPage(offset,pageSize);
        }
    }
    //8,统计查询
    public void printDeptStats(){
        try(SqlSession session = MyBatisUtil.getSqlSession()){
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            List<Map<String,Object>> stats = mapper.groupByDept();
            System.out.println("====部门统计====");
            System.out.println("部门名称\t人数\t平均工资");
            for (Map<String,Object> map : stats){
                System.out.println(map.get("dname") + "\t" + map.get("emp_count") + "\t" + map.get("avg_sal"));
            }
        }
    }
}
