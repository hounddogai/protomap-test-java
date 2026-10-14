package com.acme.finance.closeops.periodclose.window;

import java.util.List;
import java.util.Optional;

/** Keeps period close snapshots by code. */
public interface PeriodCloseSnapshotStore {
    Optional<PeriodCloseSnapshot> find(String code);

    void save(PeriodCloseSnapshot item);

    boolean remove(String code);

    List<PeriodCloseSnapshot> list();
}
