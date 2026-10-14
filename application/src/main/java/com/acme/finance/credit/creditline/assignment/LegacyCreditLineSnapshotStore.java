package com.acme.finance.credit.creditline.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy credit line snapshots by code. */
public interface LegacyCreditLineSnapshotStore {
    Optional<LegacyCreditLineSnapshot> find(String code);

    void save(LegacyCreditLineSnapshot item);

    boolean remove(String code);

    List<LegacyCreditLineSnapshot> list();
}
