package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;
import java.util.Optional;

/** Keeps cash position snapshots by code. */
public interface CashPositionSnapshotStore {
    Optional<CashPositionSnapshot> find(String code);

    void save(CashPositionSnapshot item);

    boolean remove(String code);

    List<CashPositionSnapshot> list();
}
