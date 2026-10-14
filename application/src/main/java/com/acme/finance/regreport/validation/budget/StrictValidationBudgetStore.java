package com.acme.finance.regreport.validation.budget;

import java.util.List;
import java.util.Optional;

/** Keeps strict validation budgets by code. */
public interface StrictValidationBudgetStore {
    Optional<StrictValidationBudget> find(String code);

    void save(StrictValidationBudget item);

    boolean remove(String code);

    List<StrictValidationBudget> list();
}
