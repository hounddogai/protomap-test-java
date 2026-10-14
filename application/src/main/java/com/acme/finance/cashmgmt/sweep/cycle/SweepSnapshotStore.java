package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps sweep snapshots by code. */
public interface SweepSnapshotStore {
    Optional<SweepSnapshot> find(String code);

    void save(SweepSnapshot item);

    boolean remove(String code);

    List<SweepSnapshot> list();
}
