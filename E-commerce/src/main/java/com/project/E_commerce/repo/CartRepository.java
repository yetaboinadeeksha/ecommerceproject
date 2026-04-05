package com.project.E_commerce.repo;

import com.project.E_commerce.model.Cart;
import com.project.E_commerce.model.UserDtls;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    public Cart findByProductIdAndUserId(Integer productId, Integer userId);

    public Integer countByUserId(Integer userId);

    public List<Cart> findByUserId(Integer userId);

    @Transactional
    @Modifying
    public void deleteByUser(UserDtls user);
}
