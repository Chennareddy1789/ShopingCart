package Hibernete_Online_Shopingcart_Project_dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Hibernete_Online_Shopingcart_Project_entity.Cart;
import Hibernete_Online_Shopingcart_Project_entity.Product;
import Hibernete_Online_Shopingcart_Project_entity.User;

public class ShoppingCartDao {
	Scanner sc=new Scanner(System.in);
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("mysql-config");
	public void saveProduct()
	{
		Product product=new Product();
		System.out.println("enter the product id:");
		product.setProductId(sc.nextInt());
		System.out.println("enter the product title:");
		sc.nextLine();
		product.setTitle(sc.nextLine());
		System.out.println("enter the product brand:");
		product.setBrand(sc.nextLine());
		System.out.println("enter the product price:");
		product.setPrice(sc.nextInt());
		
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		em.persist(product);
		
		et.commit();
		em.close();
	}
	public void saveUserWithCart()
	{
		User user=new User();
		System.out.println("enter the user id:");
		user.setUserId(sc.nextInt());
		System.out.println("enter the user name:");
		sc.nextLine();
		user.setUserName(sc.nextLine());
		System.out.println("enter the user email:");
		user.setEmail(sc.nextLine());
		System.out.println("enter the location:");
		user.setLocation(sc.nextLine());
		System.out.println("enter the city:");
		user.setCity(sc.nextLine());
		
		Cart cart=new Cart();
		System.out.println("enter the cart id:");
		cart.setCartId(sc.nextInt());
		
		//Mapping User Object into Cart object
		user.setCart(cart);
		
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		em.persist(user);
		em.persist(cart);
		
		et.commit();
		em.close();
	}
	public void addProductToUserCart()
	{
		EntityManager em=emf.createEntityManager();
		
		System.out.println("enter the product id to add in cart:");
		Product product=em.find(Product.class, sc.nextInt());
		if(product!=null)
		{
			System.out.println("enter the user id to confirm:");
			User user=em.find(User.class, sc.nextInt());
			if(user!=null)
			{
				Cart cart=user.getCart();
				List<Product> pList=cart.getProducts();
				pList.add(product);
				
				EntityTransaction et=em.getTransaction();
				et.begin();
				
				em.merge(cart);
				
				et.commit();
				em.close();
			}
			else
			{
				System.out.println("user not found!!!");
			}
		}
		else
		{
			System.out.println("product not found!!!");
		}
	}
	public void removeProductFromCart()
	{
		EntityManager em=emf.createEntityManager();
		
		System.out.println("enter user id to find cart:");
		User user=em.find(User.class, sc.nextInt());
		{
			if(user!=null)
			{
				Cart cart=user.getCart();
				List<Product> pList=cart.getProducts();
				System.out.println("List of Products:");
				for(Product p: pList)
				{
					System.out.println(p);
				}
				System.out.println("enter the product id in the list to remove:");
				int productIdToRemove=sc.nextInt();
				Product product=em.find(Product.class, productIdToRemove);
				if(product!=null)
				{
					EntityTransaction et=em.getTransaction();
					et.begin();
					//remove product from list
					pList.remove(product);
					//update cart to remove the product from DB
					em.merge(cart);
					
					et.commit();
				}
				else
				{
					System.out.println("product not found!!!");
				}
			}
			else
			{
				System.out.println("user not found!!!");
			}
		}
	}
	public void findAllProductsInCart()
	{
		EntityManager em=emf.createEntityManager();
		
		System.out.println("enter the user id:");
		User user=em.find(User.class, sc.nextInt());
		{
			if(user!=null)
			{
				Cart cart=user.getCart();
				List<Product> pList=cart.getProducts();
				for(Product p:pList)
				{
					System.out.println(p);
				}
			}
			else
			{
				System.out.println("user not found!!!");
			}
		}
	}
}