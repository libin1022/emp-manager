package com.gzyz;

import com.gzyz.mapper.EmpMapper;
import com.gzyz.pojo.Emp;
import com.gzyz.service.EmpService;

import java.util.List;
import java.util.Scanner;

public class App {
    private static EmpService empService = new EmpService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while(true){
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    findAllEmp();
                    break;
                case 2:
                    findById();
                    break;
                case 3:
                    addEmp();
                    break;
                case 4:
                    updateEmp();
                    break;
                case 5:
                    deleteEmp();
                    break;
                case 6:
                    searchEmp();
                    break;
                case 7:
                    pageQuery();
                    break;
                case 8:
                    empService.printDeptStats();
                    break;
                case 0:
                    System.out.println("感谢使用，再见！");
                    return;
                default:
                    System.out.println("输入错误，请重新输入！");
            }
        }
    }
    private static void printMenu(){
        System.out.println("\n====员工管理系统====");
        System.out.println("1.查询所有员工");
        System.out.println("2.根据编号查询");
        System.out.println("3.新增员工");
        System.out.println("4.修改员工");
        System.out.println("5.删除员工");
        System.out.println("6.高级搜索");
        System.out.println("7.分页查询");
        System.out.println("8.部门统计");
        System.out.println("0.退出");
        System.out.print("请选择：");
    }
    private static void findAllEmp(){
        List<Emp> list = empService.findAll();
        System.out.println("编号\t姓名\t职位\t工资\t部门");
        for (Emp e : list){
            System.out.println(e.getEmpno() + "\t" + e.getEname() + "\t" + e.getJob() + "\t" + e.getSal() + "\t" + e.getDeptno());
        }
    }
    private static void findById(){
        System.out.print("请输入员工编号：");
        int empno = scanner.nextInt();
        Emp emp = empService.findById(empno);
        if (emp != null){
            System.out.println(emp);
        }else {
            System.out.println("员工不存在");
        }
    }
    private static void addEmp(){
        System.out.println("请输入员工信息");
        System.out.print("编号：");
        int empno = scanner.nextInt();
        System.out.println("姓名：");
        String ename = scanner.nextLine();
        System.out.println("职位：");
        String job = scanner.nextLine();
        System.out.println("工资：");
        double sal = scanner.nextDouble();
        System.out.println("部门编号：");
        int deptno = scanner.nextInt();
        Emp emp = new Emp(empno,ename,job,sal,deptno);
        if (empService.addEmp(emp)){
            System.out.println("添加成功!");
        }else {
            System.out.println("添加失败!");
        }
    }
    private static void updateEmp(){
        System.out.println("请输入要修改的员工编号");
        int empno = scanner.nextInt();
        Emp emp = empService.findById(empno);
        if (emp == null){
            System.out.println("员工不存在");
            return;
        }
        System.out.println("姓名(" + emp.getEname() + ")：");
        String ename = scanner.nextLine();
        if (!ename.isEmpty()) emp.setEname(ename);
        System.out.println("职位(" + emp.getJob() + ")：");
        String job = scanner.nextLine();
        if (!job.isEmpty()) emp.setJob(job);
        System.out.println("工资(" + emp.getSal() + ")：");
        String salStr = scanner.nextLine();
        if (!salStr.isEmpty()) emp.setSal(Double.parseDouble(salStr));
        if (empService.updateEmp(emp)){
            System.out.println("修改成功!");
        }else {
            System.out.println("修改失败!");
        }
    }
    private static void deleteEmp(){
        System.out.println("请输入要删除的员工编号");
        int empno = scanner.nextInt();
        if (empService.deleteEmp(empno)){
            System.out.println("删除成功!");
        }else {
            System.out.println("删除失败!");
        }
    }
    private static void searchEmp(){
        System.out.println("请输入搜索条件(留空表示不限制) :");
        System.out.print("员工姓名：");
        String ename = scanner.nextLine();
        System.out.print("职位：");
        String job = scanner.nextLine();
        System.out.print("最低工资：");
        String minSalStr = scanner.nextLine();
        System.out.println("最高工资：");
        String maxSalStr = scanner.nextLine();
        System.out.print("部门编号：");
        String deptnoStr = scanner.nextLine();
        Double minSal = minSalStr.isEmpty() ? null : Double.parseDouble(minSalStr);
        Double maxSal = maxSalStr.isEmpty() ? null : Double.parseDouble(maxSalStr);
        List<Emp> list = empService.search(ename,job,minSal,maxSal,deptnoStr.isEmpty() ? null : Integer.parseInt(deptnoStr));
        System.out.println("共找到" + list.size() + "条记录");
        for (Emp e : list){
            System.out.println(e);
        }
    }
    private static void pageQuery(){
        System.out.println("请输入页码:");
        int pageNum = scanner.nextInt();
        System.out.println("请输入每页记录数:");
        int pageSize = scanner.nextInt();
        List<Emp> list = empService.findByPage(pageNum,pageSize);
        System.out.println("第" + pageNum + "页共" + list.size() + "条记录");
        for (Emp e : list){
            System.out.println(e);
        }
    }
}
