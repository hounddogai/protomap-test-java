package com.acme.finance.closeops.consolidation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive consolidation estimates by code. */
public interface AdaptiveConsolidationEstimateStore {
    Optional<AdaptiveConsolidationEstimate> find(String code);

    void save(AdaptiveConsolidationEstimate item);

    boolean remove(String code);

    List<AdaptiveConsolidationEstimate> list();
}
