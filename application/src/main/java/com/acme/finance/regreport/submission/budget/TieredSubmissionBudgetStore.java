package com.acme.finance.regreport.submission.budget;

import java.util.List;
import java.util.Optional;

/** Keeps tiered submission budgets by code. */
public interface TieredSubmissionBudgetStore {
    Optional<TieredSubmissionBudget> find(String code);

    void save(TieredSubmissionBudget item);

    boolean remove(String code);

    List<TieredSubmissionBudget> list();
}
