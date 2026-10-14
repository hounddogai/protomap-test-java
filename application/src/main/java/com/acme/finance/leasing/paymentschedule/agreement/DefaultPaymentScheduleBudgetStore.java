package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps default payment schedule budgets by code. */
public interface DefaultPaymentScheduleBudgetStore {
    Optional<DefaultPaymentScheduleBudget> find(String code);

    void save(DefaultPaymentScheduleBudget item);

    boolean remove(String code);

    List<DefaultPaymentScheduleBudget> list();
}
