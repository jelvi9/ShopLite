
package com.darwinruiz.shoplite.repositories;

import com.darwinruiz.shoplite.models.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


public class ProductRepository {
    private static final List<Product> DATA = new ArrayList<>();
    private static final AtomicLong ID = new AtomicLong(1000);

    static {
        DATA.add(new Product(nextId(), "Teclado mecánico", 59.99));
        DATA.add(new Product(nextId(), "Mouse inalámbrico", 24.90));
        DATA.add(new Product(nextId(), "Monitor 24", 149.00));
        DATA.add(new Product(nextId(), "USB 64GB", 12.99));
        DATA.add(new Product(nextId(), "Headset gamer", 79.00));
        DATA.add(new Product(nextId(), "Hub USB-C", 34.25));
        DATA.add(new Product(nextId(), "SSD 1TB", 89.90));
        DATA.add(new Product(nextId(), "Laptop 14", 699.00));
        DATA.add(new Product(nextId(), "Silla ergonómica", 129.99));
        DATA.add(new Product(nextId(), "Webcam", 39.50));
    }

    public static List<Product> findAll() {
        return Collections.unmodifiableList(DATA);
    }

    public static void save(Product p) {
        DATA.add(p);
    }

    public static long nextId() {
        return ID.incrementAndGet();
    }
}
