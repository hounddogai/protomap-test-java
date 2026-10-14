package com.acme.finance.investor.fund.budget;

import java.util.List;
import java.util.Optional;

/** Keeps fund budgets by code. */
public interface FundBudgetStore {
    Optional<FundBudget> find(String code);

    void save(FundBudget item);

    boolean remove(String code);

    List<FundBudget> list();
}
