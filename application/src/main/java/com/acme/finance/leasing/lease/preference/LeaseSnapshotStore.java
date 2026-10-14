package com.acme.finance.leasing.lease.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lease snapshots by code. */
public interface LeaseSnapshotStore {
    Optional<LeaseSnapshot> find(String code);

    void save(LeaseSnapshot item);

    boolean remove(String code);

    List<LeaseSnapshot> list();
}
