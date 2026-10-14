package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach allocations by code. */
public interface PolicyBreachAllocationStore {
    Optional<PolicyBreachAllocation> find(String code);

    void save(PolicyBreachAllocation item);

    boolean remove(String code);

    List<PolicyBreachAllocation> list();
}
