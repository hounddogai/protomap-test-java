package com.acme.finance.closeops.consolidation.review;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation adjustments by code. */
public interface ConsolidationAdjustmentStore {
    Optional<ConsolidationAdjustment> find(String code);

    void save(ConsolidationAdjustment item);

    boolean remove(String code);

    List<ConsolidationAdjustment> list();
}
