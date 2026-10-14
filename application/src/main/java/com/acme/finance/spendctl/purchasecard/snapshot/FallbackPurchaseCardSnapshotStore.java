package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps fallback purchase card snapshots by code. */
public interface FallbackPurchaseCardSnapshotStore {
    Optional<FallbackPurchaseCardSnapshot> find(String code);

    void save(FallbackPurchaseCardSnapshot item);

    boolean remove(String code);

    List<FallbackPurchaseCardSnapshot> list();
}
