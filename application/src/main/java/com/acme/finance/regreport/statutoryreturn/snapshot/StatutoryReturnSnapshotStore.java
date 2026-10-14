package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return snapshots by code. */
public interface StatutoryReturnSnapshotStore {
    Optional<StatutoryReturnSnapshot> find(String code);

    void save(StatutoryReturnSnapshot item);

    boolean remove(String code);

    List<StatutoryReturnSnapshot> list();
}
