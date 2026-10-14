package com.acme.finance.cashmgmt.pool.score;

import java.util.List;
import java.util.Optional;

/** Keeps pool snapshots by code. */
public interface PoolSnapshotStore {
    Optional<PoolSnapshot> find(String code);

    void save(PoolSnapshot item);

    boolean remove(String code);

    List<PoolSnapshot> list();
}
