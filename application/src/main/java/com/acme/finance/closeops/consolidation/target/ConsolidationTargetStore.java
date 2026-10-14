package com.acme.finance.closeops.consolidation.target;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation targets by code. */
public interface ConsolidationTargetStore {
    Optional<ConsolidationTarget> find(String code);

    void save(ConsolidationTarget item);

    boolean remove(String code);

    List<ConsolidationTarget> list();
}
