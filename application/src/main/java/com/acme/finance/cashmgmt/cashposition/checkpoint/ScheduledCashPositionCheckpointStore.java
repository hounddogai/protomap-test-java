package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled cash position checkpoints by code. */
public interface ScheduledCashPositionCheckpointStore {
    Optional<ScheduledCashPositionCheckpoint> find(String code);

    void save(ScheduledCashPositionCheckpoint item);

    boolean remove(String code);

    List<ScheduledCashPositionCheckpoint> list();
}
