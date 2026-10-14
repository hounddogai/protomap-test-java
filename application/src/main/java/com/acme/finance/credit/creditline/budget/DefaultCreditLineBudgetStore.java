package com.acme.finance.credit.creditline.budget;

import java.util.List;
import java.util.Optional;

/** Keeps default credit line budgets by code. */
public interface DefaultCreditLineBudgetStore {
    Optional<DefaultCreditLineBudget> find(String code);

    void save(DefaultCreditLineBudget item);

    boolean remove(String code);

    List<DefaultCreditLineBudget> list();
}
