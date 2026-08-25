package com.sparta.team4.commerce_payment_system.domain.order.repository;

import com.sparta.team4.commerce_payment_system.domain.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long>, OrderRepositoryCustom {

    // 상세 조회 + 재고 복구용: 주문 + 회원 + 주문상품 + 상품까지 한 번에 로딩 (N+1 방지)
    @Query("select o from Order o " +
            "join fetch o.member " +
            "join fetch o.orderItems oi " +
            "join fetch oi.product " +          // 상품까지 fetch
            "where o.id = :orderId")
    Optional<Order> findByIdWithItems(@Param("orderId") Long orderId);
}