package com.pluralsight;

import com.pluralsight.data.SupplierDao;
import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        BasicDataSource dataSource =
                new BasicDataSource();
        dataSource.setUrl(
                "jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup26");
        SupplierDao dao =
                new SupplierDao(dataSource);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter supplier ID: ");
        int supplierId =
                Integer.parseInt(scanner.nextLine());
        Supplier supplier =
                dao.getById(supplierId);
        if (supplier != null)
        {
            System.out.println("\nSupplier Found");
            System.out.println("----------------");
            System.out.println(supplier);
        }
        else
        {
            System.out.println(
                    "No supplier found with ID "
                            + supplierId);
        }
        try
        {
            dataSource.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}