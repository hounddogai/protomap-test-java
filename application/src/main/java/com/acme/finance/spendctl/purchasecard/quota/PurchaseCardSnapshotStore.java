package com.acme.finance.spendctl.purchasecard.quota;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card snapshots by code. */
public interface PurchaseCardSnapshotStore {
    Optional<PurchaseCardSnapshot> find(String code);

    void save(PurchaseCardSnapshot item);

    boolean remove(String code);

    List<PurchaseCardSnapshot> list();
}
