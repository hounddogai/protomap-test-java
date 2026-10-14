package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled purchase card checkpoints by code. */
public interface ScheduledPurchaseCardCheckpointStore {
    Optional<ScheduledPurchaseCardCheckpoint> find(String code);

    void save(ScheduledPurchaseCardCheckpoint item);

    boolean remove(String code);

    List<ScheduledPurchaseCardCheckpoint> list();
}
