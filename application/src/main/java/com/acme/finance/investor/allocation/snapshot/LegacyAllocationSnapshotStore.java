package com.acme.finance.investor.allocation.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps legacy allocation snapshots by code. */
public interface LegacyAllocationSnapshotStore {
    Optional<LegacyAllocationSnapshot> find(String code);

    void save(LegacyAllocationSnapshot item);

    boolean remove(String code);

    List<LegacyAllocationSnapshot> list();
}
