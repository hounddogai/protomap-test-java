package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;
import java.util.Optional;

/** Keeps withholding budgets by code. */
public interface WithholdingBudgetStore {
    Optional<WithholdingBudget> find(String code);

    void save(WithholdingBudget item);

    boolean remove(String code);

    List<WithholdingBudget> list();
}
