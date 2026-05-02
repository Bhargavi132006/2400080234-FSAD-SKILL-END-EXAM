package com.klef.fsad.exam.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrderMain;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
@Service
public class SupplierOrderService {
	@Autowired
    private SupplierOrderRepository repository;

   
    public SupplierOrderMain addOrder(SupplierOrderMain order) {
        return repository.save(order);
    }

  
    public List<SupplierOrderMain> getAllOrders() {
        return repository.findAll();
    }
}

