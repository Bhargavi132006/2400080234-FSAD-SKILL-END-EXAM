package com.klef.fsad.exam.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.SupplierOrderMain;
import com.klef.fsad.exam.service.SupplierOrderService;
@RestController
@RequestMapping("/orders")
public class SupplierOrderController {
	 @Autowired
	    private SupplierOrderService service;

	   
	    @PostMapping
	    public SupplierOrderMain addOrder(@RequestBody SupplierOrderMain order) {
	        return service.addOrder(order);
	    }


	    @GetMapping
	    public List<SupplierOrderMain> getOrders() {
	        return service.getAllOrders();
	    }
	}


