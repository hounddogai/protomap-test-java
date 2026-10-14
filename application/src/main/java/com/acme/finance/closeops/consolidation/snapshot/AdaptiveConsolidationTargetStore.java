package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive consolidation targets by code. */
public interface AdaptiveConsolidationTargetStore {
    Optional<AdaptiveConsolidationTarget> find(String code);

    void save(AdaptiveConsolidationTarget item);

    boolean remove(String code);

    List<AdaptiveConsolidationTarget> list();
}
