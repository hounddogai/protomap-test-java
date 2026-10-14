package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;
import java.util.Optional;

/** Keeps cash position budgets by code. */
public interface CashPositionBudgetStore {
    Optional<CashPositionBudget> find(String code);

    void save(CashPositionBudget item);

    boolean remove(String code);

    List<CashPositionBudget> list();
}
