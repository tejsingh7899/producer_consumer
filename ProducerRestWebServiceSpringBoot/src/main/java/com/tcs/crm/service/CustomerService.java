package com.tcs.crm.service;

import com.tcs.crm.dto.CustomerDTO;
import com.tcs.crm.exception.CEAException;

import java.util.List;

public interface CustomerService {
		public CustomerDTO getCustomer(Integer customerId) throws CEAException;
		public List<CustomerDTO> getAllCustomers() throws CEAException;
	}