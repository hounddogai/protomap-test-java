package com.acme.finance.closeops.consolidation.target;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation snapshots by code. */
public interface ConsolidationSnapshotStore {
    Optional<ConsolidationSnapshot> find(String code);

    void save(ConsolidationSnapshot item);

    boolean remove(String code);

    List<ConsolidationSnapshot> list();
}
