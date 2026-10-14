package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card checkpoints by code. */
public interface PurchaseCardCheckpointStore {
    Optional<PurchaseCardCheckpoint> find(String code);

    void save(PurchaseCardCheckpoint item);

    boolean remove(String code);

    List<PurchaseCardCheckpoint> list();
}
