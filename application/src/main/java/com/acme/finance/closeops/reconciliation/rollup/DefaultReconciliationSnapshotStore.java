package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps default reconciliation snapshots by code. */
public interface DefaultReconciliationSnapshotStore {
    Optional<DefaultReconciliationSnapshot> find(String code);

    void save(DefaultReconciliationSnapshot item);

    boolean remove(String code);

    List<DefaultReconciliationSnapshot> list();
}
