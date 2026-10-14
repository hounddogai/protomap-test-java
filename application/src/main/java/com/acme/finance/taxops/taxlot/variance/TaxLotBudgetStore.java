package com.acme.finance.taxops.taxlot.variance;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot budgets by code. */
public interface TaxLotBudgetStore {
    Optional<TaxLotBudget> find(String code);

    void save(TaxLotBudget item);

    boolean remove(String code);

    List<TaxLotBudget> list();
}
