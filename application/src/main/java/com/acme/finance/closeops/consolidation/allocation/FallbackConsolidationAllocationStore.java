package com.acme.finance.closeops.consolidation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps fallback consolidation allocations by code. */
public interface FallbackConsolidationAllocationStore {
    Optional<FallbackConsolidationAllocation> find(String code);

    void save(FallbackConsolidationAllocation item);

    boolean remove(String code);

    List<FallbackConsolidationAllocation> list();
}
