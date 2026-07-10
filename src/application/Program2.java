package application;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;
import model.entities.Seller;

import java.util.List;
import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TEST 1: seller findById =====");
        System.out.println();

        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        System.out.println("Insert department Id: ");
        int Id = sc.nextInt();

        Department dep = departmentDao.findById(Id);

        System.out.println(dep);

        System.out.println("=== TEST 2: seller findAll =====");

        List<Department> list = departmentDao.findAll();
            for (Department depa : list) {
                System.out.println(depa);
            }

        System.out.println("=== TEST 3: seller update =====");
            dep = departmentDao.findById(1);
            dep.setName("Fragrance");
            departmentDao.update(dep);
        System.out.println("Update completed!");

        System.out.println("=== TEST 4: seller delete =====");

        System.out.println("Insert Id for delete:");
        int id = sc.nextInt();
        departmentDao.deleteById(id);
        System.out.println("Delete completed");


    }
}
