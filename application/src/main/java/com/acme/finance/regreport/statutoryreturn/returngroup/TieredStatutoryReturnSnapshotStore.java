package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.List;
import java.util.Optional;

/** Keeps tiered statutory return snapshots by code. */
public interface TieredStatutoryReturnSnapshotStore {
    Optional<TieredStatutoryReturnSnapshot> find(String code);

    void save(TieredStatutoryReturnSnapshot item);

    boolean remove(String code);

    List<TieredStatutoryReturnSnapshot> list();
}
