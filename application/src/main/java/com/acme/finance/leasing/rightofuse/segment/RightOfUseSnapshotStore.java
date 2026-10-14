package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;
import java.util.Optional;

/** Keeps right of use snapshots by code. */
public interface RightOfUseSnapshotStore {
    Optional<RightOfUseSnapshot> find(String code);

    void save(RightOfUseSnapshot item);

    boolean remove(String code);

    List<RightOfUseSnapshot> list();
}
