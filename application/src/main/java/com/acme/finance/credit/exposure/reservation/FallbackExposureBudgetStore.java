package com.acme.finance.credit.exposure.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps fallback exposure budgets by code. */
public interface FallbackExposureBudgetStore {
    Optional<FallbackExposureBudget> find(String code);

    void save(FallbackExposureBudget item);

    boolean remove(String code);

    List<FallbackExposureBudget> list();
}
