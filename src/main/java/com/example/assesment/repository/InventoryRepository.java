package com.example.assesment.repository;

import com.example.assesment.Model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

    List<Inventory> findByBookIdAndAvailableQtyGreaterThan(Integer id, int qty);

    Optional<Inventory> findByBookIdAndLocationId(Long id, Long id1);
}
