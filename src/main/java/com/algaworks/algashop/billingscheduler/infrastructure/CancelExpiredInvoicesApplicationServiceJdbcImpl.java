package com.algaworks.algashop.billingscheduler.infrastructure;

import com.algaworks.algashop.billingscheduler.application.CancelExpiredInvoicesApplicationService;

import org.springframework.stereotype.Service;

@Service
public class CancelExpiredInvoicesApplicationServiceJdbcImpl implements
  CancelExpiredInvoicesApplicationService {

  @Override
  public void cancelExpiredInvoices() {

  }
}
