package com.acme.finance.credit.rating.budget;

import java.util.List;
import java.util.Optional;

/** Keeps batched rating budgets by code. */
public interface BatchedRatingBudgetStore {
    Optional<BatchedRatingBudget> find(String code);

    void save(BatchedRatingBudget item);

    boolean remove(String code);

    List<BatchedRatingBudget> list();
}
