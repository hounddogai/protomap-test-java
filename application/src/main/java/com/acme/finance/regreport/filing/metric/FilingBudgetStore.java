package com.acme.finance.regreport.filing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps filing budgets by code. */
public interface FilingBudgetStore {
    Optional<FilingBudget> find(String code);

    void save(FilingBudget item);

    boolean remove(String code);

    List<FilingBudget> list();
}
