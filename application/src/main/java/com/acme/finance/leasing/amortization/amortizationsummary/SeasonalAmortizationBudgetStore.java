package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal amortization budgets by code. */
public interface SeasonalAmortizationBudgetStore {
    Optional<SeasonalAmortizationBudget> find(String code);

    void save(SeasonalAmortizationBudget item);

    boolean remove(String code);

    List<SeasonalAmortizationBudget> list();
}
