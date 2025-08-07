package org.jsp.MerchantProductApp.controller;

import java.util.Scanner;

import org.jsp.MerchantProductApp.dao.MerchantDao;
import org.jsp.MerchantProductApp.dao.ProductDao;
import org.jsp.MerchantProductApp.dto.Merchant;
import org.jsp.MerchantProductApp.dto.Product;

public class MerchantProductController {

	static Scanner sc = new Scanner(System.in);
	static MerchantDao mdao = new MerchantDao();
	static ProductDao pdao = new ProductDao();

	public static void main(String[] args) {

		System.out.println();
		System.out.println("Merchant_Product_App");
		System.out.println("=========================");
		System.out.println("1. Save Merchant");
		System.out.println("2. Update Merchant");
		System.out.println("3. Find Merchant By Id");
		System.out.println("4. Verify Merchant By Email And Password");
		System.out.println("5. Verify Merchant By Phone And Password");

		System.out.println("6. Add Product");
		System.out.println("7. Update Product");
		System.out.println("8. Find Product By Merchant Id");
		System.out.println("9. Find Products By Brand");
		System.out.println("10. Find Products By Category");
		System.out.println();

		System.out.print("Enter Your Choice: ");
		int choice = sc.nextInt();
		sc.nextLine();

		switch (choice) {
		case 1:
			saveMerchant();
			break;
		case 2:
			updateMerchant();
			break;
		case 3:
			findMerchantById();
			break;
		case 4:
			verifyMerchantByEmailAndPassword();
			break;
		case 5:
			verifyMerchantByPhoneAndPassword();
			break;
		case 6:
			addProduct();
			break;
		case 7:
			updateProduct();
			break;
		case 8:
			findProductById();
			break;
		case 9:
			findProductByBrand();
			break;
		case 10:
			findProductByCategory();
			break;
		default:
			System.err.println("Invalid choice.");
			break;
		}
	}

	private static void saveMerchant() {
		System.out.println("----------- Enter Merchant Info -----------");
		System.out.println();

		System.out.print("Enter Your Name: ");
		String name = sc.nextLine();
		System.out.println();

		System.out.print("Enter Your Phone Number: ");
		long ph = sc.nextLong();
		sc.nextLine();
		System.out.println();

		System.out.print("Enter Your GST Number: ");
		String gst = sc.nextLine();
		System.out.println();

		System.out.print("Enter Your Email Id: ");
		String mail = sc.next();
		System.out.println();

		System.out.print("Enter Your Password: ");
		String pass = sc.next();
		System.out.println();

		Merchant m = new Merchant();
		m.setName(name);
		m.setPhone(ph);
		m.setGst_num(gst);
		m.setEmail(mail);
		m.setPassword(pass);

		Merchant mdb = mdao.saveMerchant(m);
		System.out.println();
		System.out.println("Merchant is saved with ID: " + mdb.getId());
	}

	private static void updateMerchant() {
		System.out.println("----------- Update Merchant Info -----------");
		System.out.println();

		System.out.print("Enter Your Merchant ID to Update: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println();

		System.out.print("Enter Your Name: ");
		String name = sc.nextLine();
		System.out.println();

		System.out.print("Enter Your Phone Number: ");
		long ph = sc.nextLong();
		sc.nextLine();
		System.out.println();

		System.out.print("Enter Your GST Number: ");
		String gst = sc.nextLine();
		System.out.println();

		System.out.print("Enter Your Email Id: ");
		String mail = sc.next();
		System.out.println();

		System.out.print("Enter Your Password: ");
		String pass = sc.next();
		System.out.println();

		Merchant m = new Merchant();
		m.setId(id);
		m.setName(name);
		m.setPhone(ph);
		m.setGst_num(gst);
		m.setEmail(mail);
		m.setPassword(pass);

		Merchant updated = mdao.updateMerchant(m);
		if (updated != null) {
			System.out.println("Merchant updated successfully with ID: " + updated.getId());
		} else {
			System.out.println();
			System.err.println("Merchant update failed. ID not found.");
		}
	}

	private static void findMerchantById() {
		System.out.println("----------- Find Merchant By ID -----------");
		System.out.print("Enter Merchant ID: ");
		int id = sc.nextInt();

		Merchant m = mdao.findMerchantById(id);

		if (m != null) {
			System.out.println("\n Merchant Details:");
			System.out.println("ID       : " + m.getId());
			System.out.println("Name     : " + m.getName());
			System.out.println("Phone    : " + m.getPhone());
			System.out.println("GST No.  : " + m.getGst_num());
			System.out.println("Email    : " + m.getEmail());
		} else {
			System.out.println();
			System.err.println("No Merchant found with ID: " + id);
		}
	}

	private static void verifyMerchantByEmailAndPassword() {
		System.out.println("----------- Verify Merchant by Email and Password -----------");

		System.out.print("Enter Email: ");
		String email = sc.next();

		System.out.print("Enter Password: ");
		String password = sc.next();

		Merchant m = mdao.verifyMerchantByEmailAndPassword(email, password);

		if (m != null) {
			System.out.println("\n Merchant Verified Successfully!");
//			System.out.println("ID       : " + m.getId());
//			System.out.println("Name     : " + m.getName());
//			System.out.println("Phone    : " + m.getPhone());
//			System.out.println("GST No.  : " + m.getGst_num());
//			System.out.println("Email    : " + m.getEmail());
		} else {
			System.out.println();
			System.err.println(" Invalid email or password.");
		}
	}

	private static void verifyMerchantByPhoneAndPassword() {
		System.out.println("----------- Verify Merchant by Phone and Password -----------");

		System.out.print("Enter Phone Number: ");
		long phone = sc.nextLong();

		System.out.print("Enter Password: ");
		String password = sc.next();

		Merchant m = mdao.verifyMerchantByPhoneAndPassword(phone, password);

		if (m != null) {
			System.out.println("\n Merchant Verified Successfully!");
//			System.out.println("ID       : " + m.getId());
//			System.out.println("Name     : " + m.getName());
//			System.out.println("Phone    : " + m.getPhone());
//			System.out.println("GST No.  : " + m.getGst_num());
//			System.out.println("Email    : " + m.getEmail());
		} else {
			System.out.println();
			System.err.println(" Invalid phone number or password.");
		}
	}

	private static void addProduct() {
		System.out.println("----------- Add Product -----------");
		System.out.print("Enter Merchant Id: ");
		int merchantId = sc.nextInt();
		sc.nextLine();
		System.out.println();

		System.out.print("Enter Product Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Brand: ");
		String brand = sc.nextLine();

		System.out.print("Enter Category: ");
		String category = sc.nextLine();

		System.out.print("Enter Cost: ");
		double cost = sc.nextDouble();
		sc.nextLine();

		Product product = new Product();
		product.setName(name);
		product.setBrand(brand);
		product.setCategory(category);
		product.setCost(cost);

		Product saved = pdao.addProduct(merchantId, product);

		if (saved != null) {
			System.out.println(" Product added successfully to Merchant ID: " + merchantId);
		} else {
			System.err.println(" Failed to add product. Merchant ID not found.");
		}
	}

	private static void updateProduct() {
		System.out.println("----------- Update Product Info -----------");
		System.out.print("Enter Product ID to Update: ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter New Name: ");
		String name = sc.nextLine();

		System.out.print("Enter New Brand: ");
		String brand = sc.nextLine();

		System.out.print("Enter New Category: ");
		String category = sc.nextLine();

		System.out.print("Enter New Cost: ");
		double cost = sc.nextDouble();
		sc.nextLine();

		Product p = new Product();
		p.setId(id);
		p.setName(name);
		p.setBrand(brand);
		p.setCategory(category);
		p.setCost(cost);

		Product updated = pdao.updateProduct(p);
		if (updated != null) {
			System.out.println("Product updated successfully.");
		} else {
			System.err.println("Product update failed. ID not found.");
		}
	}

	private static void findProductById() {
		System.out.println("----------- Find Product -----------");
		System.out.print("Enter Merchant ID: ");
		int merchantId = sc.nextInt();

		java.util.List<Product> products = pdao.findProductsByMerchantId(merchantId);

		if (products.isEmpty()) {
			System.err.println("No products found for this merchant.");
		} else {
			System.out.println("\nProducts for Merchant ID: " + merchantId);
			for (Product p : products) {
				System.out.println("----------------------------");
				System.out.println("ID       : " + p.getId());
				System.out.println("Name     : " + p.getName());
				System.out.println("Brand    : " + p.getBrand());
				System.out.println("Category : " + p.getCategory());
				System.out.println("Cost     : " + p.getCost());
			}
		}
	}
	
	private static void findProductByBrand() {
		System.out.println("----------- Find Product -----------");
		System.out.print("Enter Brand Name: ");
		String brand = sc.nextLine();

		java.util.List<Product> products = pdao.findProductsByBrand(brand);

		if (products.isEmpty()) {
			System.err.println("No products found for this brand.");
		} else {
			System.out.println("\nProducts under Brand: " + brand);
			for (Product p : products) {
				System.out.println("----------------------------");
				System.out.println("ID       : " + p.getId());
				System.out.println("Name     : " + p.getName());
				System.out.println("Brand    : " + p.getBrand());
				System.out.println("Category : " + p.getCategory());
				System.out.println("Cost     : " + p.getCost());
			}
		}
	}

	private static void findProductByCategory() {
		System.out.println("----------- Find Product -----------");
		System.out.print("Enter Category Name: ");
		String category = sc.nextLine();

		java.util.List<Product> products = pdao.findProductsByCategory(category);

		if (products.isEmpty()) {
			System.err.println("No products found under this category.");
		} else {
			System.out.println("\nProducts under Category: " + category);
			for (Product p : products) {
				System.out.println("----------------------------");
				System.out.println("ID       : " + p.getId());
				System.out.println("Name     : " + p.getName());
				System.out.println("Brand    : " + p.getBrand());
				System.out.println("Category : " + p.getCategory());
				System.out.println("Cost     : " + p.getCost());
			}
		}
	}

}
