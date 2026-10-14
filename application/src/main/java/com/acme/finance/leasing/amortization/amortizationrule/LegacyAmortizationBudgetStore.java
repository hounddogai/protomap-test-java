package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.List;
import java.util.Optional;

/** Keeps legacy amortization budgets by code. */
public interface LegacyAmortizationBudgetStore {
    Optional<LegacyAmortizationBudget> find(String code);

    void save(LegacyAmortizationBudget item);

    boolean remove(String code);

    List<LegacyAmortizationBudget> list();
}
