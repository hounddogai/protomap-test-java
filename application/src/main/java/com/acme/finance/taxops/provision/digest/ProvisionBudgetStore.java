package com.acme.finance.taxops.provision.digest;

import java.util.List;
import java.util.Optional;

/** Keeps provision budgets by code. */
public interface ProvisionBudgetStore {
    Optional<ProvisionBudget> find(String code);

    void save(ProvisionBudget item);

    boolean remove(String code);

    List<ProvisionBudget> list();
}
