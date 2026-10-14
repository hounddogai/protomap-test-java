package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.List;
import java.util.Optional;

/** Keeps fallback receipt budgets by code. */
public interface FallbackReceiptBudgetStore {
    Optional<FallbackReceiptBudget> find(String code);

    void save(FallbackReceiptBudget item);

    boolean remove(String code);

    List<FallbackReceiptBudget> list();
}
