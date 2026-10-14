package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.List;
import java.util.Optional;

/** Keeps global cash position snapshots by code. */
public interface GlobalCashPositionSnapshotStore {
    Optional<GlobalCashPositionSnapshot> find(String code);

    void save(GlobalCashPositionSnapshot item);

    boolean remove(String code);

    List<GlobalCashPositionSnapshot> list();
}
