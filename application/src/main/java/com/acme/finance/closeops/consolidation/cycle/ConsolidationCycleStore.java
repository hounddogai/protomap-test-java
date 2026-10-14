package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation cycles by code. */
public interface ConsolidationCycleStore {
    Optional<ConsolidationCycle> find(String code);

    void save(ConsolidationCycle item);

    boolean remove(String code);

    List<ConsolidationCycle> list();
}
