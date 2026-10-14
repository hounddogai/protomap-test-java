package com.acme.finance.closeops.accrual.window;

import java.util.List;
import java.util.Optional;

/** Keeps accrual allocations by code. */
public interface AccrualAllocationStore {
    Optional<AccrualAllocation> find(String code);

    void save(AccrualAllocation item);

    boolean remove(String code);

    List<AccrualAllocation> list();
}
