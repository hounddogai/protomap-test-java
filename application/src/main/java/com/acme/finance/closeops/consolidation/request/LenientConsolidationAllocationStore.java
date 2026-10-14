package com.acme.finance.closeops.consolidation.request;

import java.util.List;
import java.util.Optional;

/** Keeps lenient consolidation allocations by code. */
public interface LenientConsolidationAllocationStore {
    Optional<LenientConsolidationAllocation> find(String code);

    void save(LenientConsolidationAllocation item);

    boolean remove(String code);

    List<LenientConsolidationAllocation> list();
}
