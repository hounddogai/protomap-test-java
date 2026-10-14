package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps tax return allocations by code. */
public interface TaxReturnAllocationStore {
    Optional<TaxReturnAllocation> find(String code);

    void save(TaxReturnAllocation item);

    boolean remove(String code);

    List<TaxReturnAllocation> list();
}
