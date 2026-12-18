// Main Entry Point

package com.app;

import com.products.jellos.*;
import com.products.donuts.*;

public class Main {
  public static void main() {
    // Create sample products
    ButterScotch product1 = new ButterScotch(100);
    LemonTajin product2 = new LemonTajin(50);
    SaltedCucumber product3 = new SaltedCucumber(25);
    GlazedDonut product4 = new GlazedDonut(50);

    // Get product String (Name + Type)
    System.out.println("Product 1 String: " + product1.toString());
    System.out.println("Product 2 String: " + product2.toString());
    System.out.println("Product 3 String: " + product3.toString());
    System.out.println("Product 4 String: " + product4.toString());

    // Get product Cost
    System.out.println("Product 1 Cost: " + product1.getCost());
    System.out.println("Product 2 Cost: " + product2.getCost());
    System.out.println("Product 3 Cost: " + product3.getCost());
    System.out.println("Product 4 Cost: " + product4.getCost());
  }
}
