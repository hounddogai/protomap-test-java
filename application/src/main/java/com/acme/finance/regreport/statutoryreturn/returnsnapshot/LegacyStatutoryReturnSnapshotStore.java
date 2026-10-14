package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps legacy statutory return snapshots by code. */
public interface LegacyStatutoryReturnSnapshotStore {
    Optional<LegacyStatutoryReturnSnapshot> find(String code);

    void save(LegacyStatutoryReturnSnapshot item);

    boolean remove(String code);

    List<LegacyStatutoryReturnSnapshot> list();
}
