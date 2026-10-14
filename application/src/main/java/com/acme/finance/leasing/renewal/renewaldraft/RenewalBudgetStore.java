package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.List;
import java.util.Optional;

/** Keeps renewal budgets by code. */
public interface RenewalBudgetStore {
    Optional<RenewalBudget> find(String code);

    void save(RenewalBudget item);

    boolean remove(String code);

    List<RenewalBudget> list();
}
