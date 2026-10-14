package com.acme.finance.taxops.taxlot.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback tax lot budgets by code. */
public interface FallbackTaxLotBudgetStore {
    Optional<FallbackTaxLotBudget> find(String code);

    void save(FallbackTaxLotBudget item);

    boolean remove(String code);

    List<FallbackTaxLotBudget> list();
}
