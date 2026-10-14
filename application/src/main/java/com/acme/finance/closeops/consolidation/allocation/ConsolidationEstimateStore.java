package com.acme.finance.closeops.consolidation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation estimates by code. */
public interface ConsolidationEstimateStore {
    Optional<ConsolidationEstimate> find(String code);

    void save(ConsolidationEstimate item);

    boolean remove(String code);

    List<ConsolidationEstimate> list();
}
