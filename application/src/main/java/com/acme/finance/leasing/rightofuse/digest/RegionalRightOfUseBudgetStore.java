package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;
import java.util.Optional;

/** Keeps regional right of use budgets by code. */
public interface RegionalRightOfUseBudgetStore {
    Optional<RegionalRightOfUseBudget> find(String code);

    void save(RegionalRightOfUseBudget item);

    boolean remove(String code);

    List<RegionalRightOfUseBudget> list();
}
