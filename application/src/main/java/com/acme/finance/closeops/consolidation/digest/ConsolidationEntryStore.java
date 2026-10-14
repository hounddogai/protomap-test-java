package com.acme.finance.closeops.consolidation.digest;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation entries by code. */
public interface ConsolidationEntryStore {
    Optional<ConsolidationEntry> find(String code);

    void save(ConsolidationEntry item);

    boolean remove(String code);

    List<ConsolidationEntry> list();
}
