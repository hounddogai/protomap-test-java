package com.acme.finance.spendctl.purchasecard.budget;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card budgets by code. */
public interface PurchaseCardBudgetStore {
    Optional<PurchaseCardBudget> find(String code);

    void save(PurchaseCardBudget item);

    boolean remove(String code);

    List<PurchaseCardBudget> list();
}
