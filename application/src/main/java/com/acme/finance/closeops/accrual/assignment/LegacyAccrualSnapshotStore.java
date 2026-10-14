package com.acme.finance.closeops.accrual.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy accrual snapshots by code. */
public interface LegacyAccrualSnapshotStore {
    Optional<LegacyAccrualSnapshot> find(String code);

    void save(LegacyAccrualSnapshot item);

    boolean remove(String code);

    List<LegacyAccrualSnapshot> list();
}
