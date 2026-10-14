package com.acme.finance.leasing.paymentschedule.request;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule budgets by code. */
public interface PaymentScheduleBudgetStore {
    Optional<PaymentScheduleBudget> find(String code);

    void save(PaymentScheduleBudget item);

    boolean remove(String code);

    List<PaymentScheduleBudget> list();
}
