package com.acme.finance.regreport.validation.template;

import java.util.List;
import java.util.Optional;

/** Keeps validation budgets by code. */
public interface ValidationBudgetStore {
    Optional<ValidationBudget> find(String code);

    void save(ValidationBudget item);

    boolean remove(String code);

    List<ValidationBudget> list();
}
