package com.acme.finance.credit.exposure.budget;

import java.util.List;
import java.util.Optional;

/** Keeps pending exposure budgets by code. */
public interface PendingExposureBudgetStore {
    Optional<PendingExposureBudget> find(String code);

    void save(PendingExposureBudget item);

    boolean remove(String code);

    List<PendingExposureBudget> list();
}
