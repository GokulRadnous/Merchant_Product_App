package org.jsp.MerchantProductApp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import org.jsp.MerchantProductApp.dto.Merchant;

public class MerchantDao {
	EntityManagerFactory fac = Persistence.createEntityManagerFactory("dev");
	EntityManager man = fac.createEntityManager();

	public Merchant saveMerchant(Merchant m) {

		EntityTransaction tran = man.getTransaction();
		tran.begin();
		man.persist(m);
		tran.commit();
		return m;
	}

	public Merchant updateMerchant(Merchant m) {
		EntityTransaction tran = man.getTransaction();
		tran.begin();
		man.merge(m);
		tran.commit();
		return m;
	}

	public Merchant findMerchantById(int id) {
		Merchant merchant = man.find(Merchant.class, id);
		if (merchant != null) {
		    return merchant;
		} else {
		    return null;
		}

	}

	public Merchant verifyMerchantByEmailAndPassword(String email, String password) {
		try {
			return man.createQuery(
					"SELECT m FROM Merchant m WHERE m.email = ?1 AND m.password = ?2", Merchant.class)
				.setParameter(1, email)
				.setParameter(2, password)
				.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	public Merchant verifyMerchantByPhoneAndPassword(long phone, String password) {
		try {
			return man.createQuery(
					"SELECT m FROM Merchant m WHERE m.phone = ?1 AND m.password = ?2", Merchant.class)
				.setParameter(1, phone)
				.setParameter(2, password)
				.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

}
