package com.acme.finance.regreport.submission.submissionbudget;

import java.util.List;
import java.util.Optional;

/** Keeps pending submission budgets by code. */
public interface PendingSubmissionBudgetStore {
    Optional<PendingSubmissionBudget> find(String code);

    void save(PendingSubmissionBudget item);

    boolean remove(String code);

    List<PendingSubmissionBudget> list();
}
