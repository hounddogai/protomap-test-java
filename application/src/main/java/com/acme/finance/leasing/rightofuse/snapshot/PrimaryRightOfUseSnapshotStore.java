package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps primary right of use snapshots by code. */
public interface PrimaryRightOfUseSnapshotStore {
    Optional<PrimaryRightOfUseSnapshot> find(String code);

    void save(PrimaryRightOfUseSnapshot item);

    boolean remove(String code);

    List<PrimaryRightOfUseSnapshot> list();
}
