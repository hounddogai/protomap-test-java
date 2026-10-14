package com.acme.finance.closeops.consolidation.digest;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation allocations by code. */
public interface ConsolidationAllocationStore {
    Optional<ConsolidationAllocation> find(String code);

    void save(ConsolidationAllocation item);

    boolean remove(String code);

    List<ConsolidationAllocation> list();
}
