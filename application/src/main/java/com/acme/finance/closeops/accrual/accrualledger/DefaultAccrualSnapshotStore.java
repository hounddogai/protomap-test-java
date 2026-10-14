package com.acme.finance.closeops.accrual.accrualledger;

import java.util.List;
import java.util.Optional;

/** Keeps default accrual snapshots by code. */
public interface DefaultAccrualSnapshotStore {
    Optional<DefaultAccrualSnapshot> find(String code);

    void save(DefaultAccrualSnapshot item);

    boolean remove(String code);

    List<DefaultAccrualSnapshot> list();
}
