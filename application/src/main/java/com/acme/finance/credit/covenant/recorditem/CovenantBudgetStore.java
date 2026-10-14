package com.acme.finance.credit.covenant.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps covenant budgets by code. */
public interface CovenantBudgetStore {
    Optional<CovenantBudget> find(String code);

    void save(CovenantBudget item);

    boolean remove(String code);

    List<CovenantBudget> list();
}
