package com.acme.finance.investor.commitment.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps commitment budgets by code. */
public interface CommitmentBudgetStore {
    Optional<CommitmentBudget> find(String code);

    void save(CommitmentBudget item);

    boolean remove(String code);

    List<CommitmentBudget> list();
}
