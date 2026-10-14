package com.acme.finance.taxops.filing.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps capped filing allocations by code. */
public interface CappedFilingAllocationStore {
    Optional<CappedFilingAllocation> find(String code);

    void save(CappedFilingAllocation item);

    boolean remove(String code);

    List<CappedFilingAllocation> list();
}
