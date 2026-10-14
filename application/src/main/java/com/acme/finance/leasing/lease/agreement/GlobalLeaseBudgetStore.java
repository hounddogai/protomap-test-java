package com.acme.finance.leasing.lease.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps global lease budgets by code. */
public interface GlobalLeaseBudgetStore {
    Optional<GlobalLeaseBudget> find(String code);

    void save(GlobalLeaseBudget item);

    boolean remove(String code);

    List<GlobalLeaseBudget> list();
}
