package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;
import java.util.Optional;

/** Keeps fallback right of use budgets by code. */
public interface FallbackRightOfUseBudgetStore {
    Optional<FallbackRightOfUseBudget> find(String code);

    void save(FallbackRightOfUseBudget item);

    boolean remove(String code);

    List<FallbackRightOfUseBudget> list();
}
