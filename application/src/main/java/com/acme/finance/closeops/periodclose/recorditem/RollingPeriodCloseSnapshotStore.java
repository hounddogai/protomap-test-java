package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps rolling period close snapshots by code. */
public interface RollingPeriodCloseSnapshotStore {
    Optional<RollingPeriodCloseSnapshot> find(String code);

    void save(RollingPeriodCloseSnapshot item);

    boolean remove(String code);

    List<RollingPeriodCloseSnapshot> list();
}
