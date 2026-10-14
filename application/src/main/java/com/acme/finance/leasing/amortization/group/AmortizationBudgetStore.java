package com.acme.finance.leasing.amortization.group;

import java.util.List;
import java.util.Optional;

/** Keeps amortization budgets by code. */
public interface AmortizationBudgetStore {
    Optional<AmortizationBudget> find(String code);

    void save(AmortizationBudget item);

    boolean remove(String code);

    List<AmortizationBudget> list();
}
