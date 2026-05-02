package com.klef.fsad.exam.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.SupplierOrderMain;

public interface SupplierOrderRepository extends JpaRepository<SupplierOrderMain, Integer> {
}
