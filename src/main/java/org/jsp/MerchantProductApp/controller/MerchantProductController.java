package org.jsp.MerchantProductApp.controller;

import java.util.Scanner;

import org.jsp.MerchantProductApp.dao.MerchantDao;
import org.jsp.MerchantProductApp.dto.Merchant;

public class MerchantProductController {

	static Scanner sc = new Scanner(System.in);
	static MerchantDao dao = new MerchantDao();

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

		Merchant mdb = dao.saveMerchant(m);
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

		Merchant updated = dao.updateMerchant(m);
		if (updated != null) {
			System.out.println("Merchant updated successfully with ID: " + updated.getId());
		} else {
			System.out.println("Merchant update failed. ID not found.");
		}
	}

	private static void findMerchantById() {
		System.out.println("----------- Find Merchant By ID -----------");
		System.out.print("Enter Merchant ID: ");
		int id = sc.nextInt();

		Merchant m = dao.findMerchantById(id);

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

		Merchant m = dao.verifyMerchantByEmailAndPassword(email, password);

		if (m != null) {
			System.out.println("\n Merchant Verified Successfully!");
			System.out.println("ID       : " + m.getId());
			System.out.println("Name     : " + m.getName());
			System.out.println("Phone    : " + m.getPhone());
			System.out.println("GST No.  : " + m.getGst_num());
			System.out.println("Email    : " + m.getEmail());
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

		Merchant m = dao.verifyMerchantByPhoneAndPassword(phone, password); 

		if (m != null) {
			System.out.println("\n Merchant Verified Successfully!");
			System.out.println("ID       : " + m.getId());
			System.out.println("Name     : " + m.getName());
			System.out.println("Phone    : " + m.getPhone());
			System.out.println("GST No.  : " + m.getGst_num());
			System.out.println("Email    : " + m.getEmail());
		} else {
			System.out.println();
			System.err.println(" Invalid phone number or password.");
		}
	}
}
