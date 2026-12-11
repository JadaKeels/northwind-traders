package com.pluralsight.data;

import com.pluralsight.models.Supplier;
import javax.sql.DataSource;

public class SupplierDao
{
    private DataSource dataSource;
    public SupplierDao(DataSource dataSource)
    {
        this.dataSource = dataSource;
    }
}