package com.acme.finance.credit.exposure.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps capped exposure budgets by code. */
public interface CappedExposureBudgetStore {
    Optional<CappedExposureBudget> find(String code);

    void save(CappedExposureBudget item);

    boolean remove(String code);

    List<CappedExposureBudget> list();
}
