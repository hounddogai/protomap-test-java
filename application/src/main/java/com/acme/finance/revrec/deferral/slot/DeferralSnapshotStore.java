package com.acme.finance.revrec.deferral.slot;

import java.util.List;
import java.util.Optional;

/** Keeps deferral snapshots by code. */
public interface DeferralSnapshotStore {
    Optional<DeferralSnapshot> find(String code);

    void save(DeferralSnapshot item);

    boolean remove(String code);

    List<DeferralSnapshot> list();
}
