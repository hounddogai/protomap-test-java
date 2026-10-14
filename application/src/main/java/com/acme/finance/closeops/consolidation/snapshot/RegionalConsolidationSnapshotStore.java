package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps regional consolidation snapshots by code. */
public interface RegionalConsolidationSnapshotStore {
    Optional<RegionalConsolidationSnapshot> find(String code);

    void save(RegionalConsolidationSnapshot item);

    boolean remove(String code);

    List<RegionalConsolidationSnapshot> list();
}
