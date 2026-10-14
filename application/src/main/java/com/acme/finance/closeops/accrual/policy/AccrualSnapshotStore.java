package com.acme.finance.closeops.accrual.policy;

import java.util.List;
import java.util.Optional;

/** Keeps accrual snapshots by code. */
public interface AccrualSnapshotStore {
    Optional<AccrualSnapshot> find(String code);

    void save(AccrualSnapshot item);

    boolean remove(String code);

    List<AccrualSnapshot> list();
}
