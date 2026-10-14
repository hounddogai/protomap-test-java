package com.acme.finance.closeops.consolidation.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps weighted consolidation estimates by code. */
public interface WeightedConsolidationEstimateStore {
    Optional<WeightedConsolidationEstimate> find(String code);

    void save(WeightedConsolidationEstimate item);

    boolean remove(String code);

    List<WeightedConsolidationEstimate> list();
}
