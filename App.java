package Hibernete_Online_Shopingcart_Project;

import java.util.Scanner;

import Hibernete_Online_Shopingcart_Project_dao.ShoppingCartDao;

public class App {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ShoppingCartDao s=new ShoppingCartDao();
		System.out.println("select the option:");
		System.out.println("1.saveProduct\t 2.saveUserWithCart\t 3.addProductToUserCart\t 4.removeProductFromCart\t 5.findAllProductsInCart");
		final int option =sc.nextInt();
		switch(option)
		{
			case 1:
			{
				s.saveProduct();
				break;
			}
			case 2:
			{
				s.saveUserWithCart();	
				break;
			}
			case 3:
			{
				s.addProductToUserCart();
				break;
			}
			case 4:
			{
				s.removeProductFromCart();
				break;
			}
			case 5:
			{
				s.findAllProductsInCart();
				break;
			}
			default:
			{
				System.out.println("Invalid option please select the valid option!!!");
				break;
			}
		}
	}

}
