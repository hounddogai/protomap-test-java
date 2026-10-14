package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;
import java.util.Optional;

/** Keeps right of use budgets by code. */
public interface RightOfUseBudgetStore {
    Optional<RightOfUseBudget> find(String code);

    void save(RightOfUseBudget item);

    boolean remove(String code);

    List<RightOfUseBudget> list();
}
