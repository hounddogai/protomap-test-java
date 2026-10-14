package com.acme.finance.credit.covenant.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps covenant allocations by code. */
public interface CovenantAllocationStore {
    Optional<CovenantAllocation> find(String code);

    void save(CovenantAllocation item);

    boolean remove(String code);

    List<CovenantAllocation> list();
}
