package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;
import java.util.Optional;

/** Keeps manual purchase card checkpoints by code. */
public interface ManualPurchaseCardCheckpointStore {
    Optional<ManualPurchaseCardCheckpoint> find(String code);

    void save(ManualPurchaseCardCheckpoint item);

    boolean remove(String code);

    List<ManualPurchaseCardCheckpoint> list();
}
