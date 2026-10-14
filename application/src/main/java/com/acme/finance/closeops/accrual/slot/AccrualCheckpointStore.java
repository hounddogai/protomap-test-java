package com.acme.finance.closeops.accrual.slot;

import java.util.List;
import java.util.Optional;

/** Keeps accrual checkpoints by code. */
public interface AccrualCheckpointStore {
    Optional<AccrualCheckpoint> find(String code);

    void save(AccrualCheckpoint item);

    boolean remove(String code);

    List<AccrualCheckpoint> list();
}
