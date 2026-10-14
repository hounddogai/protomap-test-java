package com.acme.finance.taxops.nexus.budget;

import java.util.List;
import java.util.Optional;

/** Keeps nexus budgets by code. */
public interface NexusBudgetStore {
    Optional<NexusBudget> find(String code);

    void save(NexusBudget item);

    boolean remove(String code);

    List<NexusBudget> list();
}
