package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;
import java.util.Optional;

/** Keeps primary purchase card snapshots by code. */
public interface PrimaryPurchaseCardSnapshotStore {
    Optional<PrimaryPurchaseCardSnapshot> find(String code);

    void save(PrimaryPurchaseCardSnapshot item);

    boolean remove(String code);

    List<PrimaryPurchaseCardSnapshot> list();
}
