package com.acme.finance.investor.capitalcall.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps capital call allocations by code. */
public interface CapitalCallAllocationStore {
    Optional<CapitalCallAllocation> find(String code);

    void save(CapitalCallAllocation item);

    boolean remove(String code);

    List<CapitalCallAllocation> list();
}
