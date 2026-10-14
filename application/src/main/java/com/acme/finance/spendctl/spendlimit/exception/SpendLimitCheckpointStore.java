package com.acme.finance.spendctl.spendlimit.exception;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit checkpoints by code. */
public interface SpendLimitCheckpointStore {
    Optional<SpendLimitCheckpoint> find(String code);

    void save(SpendLimitCheckpoint item);

    boolean remove(String code);

    List<SpendLimitCheckpoint> list();
}
