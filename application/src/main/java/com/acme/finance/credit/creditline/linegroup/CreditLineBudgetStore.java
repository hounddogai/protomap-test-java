package com.acme.finance.credit.creditline.linegroup;

import java.util.List;
import java.util.Optional;

/** Keeps credit line budgets by code. */
public interface CreditLineBudgetStore {
    Optional<CreditLineBudget> find(String code);

    void save(CreditLineBudget item);

    boolean remove(String code);

    List<CreditLineBudget> list();
}
