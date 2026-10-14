package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal purchase card checkpoints by code. */
public interface SeasonalPurchaseCardCheckpointStore {
    Optional<SeasonalPurchaseCardCheckpoint> find(String code);

    void save(SeasonalPurchaseCardCheckpoint item);

    boolean remove(String code);

    List<SeasonalPurchaseCardCheckpoint> list();
}
