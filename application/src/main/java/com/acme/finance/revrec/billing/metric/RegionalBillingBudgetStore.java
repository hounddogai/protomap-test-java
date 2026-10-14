package com.acme.finance.revrec.billing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps regional billing budgets by code. */
public interface RegionalBillingBudgetStore {
    Optional<RegionalBillingBudget> find(String code);

    void save(RegionalBillingBudget item);

    boolean remove(String code);

    List<RegionalBillingBudget> list();
}
