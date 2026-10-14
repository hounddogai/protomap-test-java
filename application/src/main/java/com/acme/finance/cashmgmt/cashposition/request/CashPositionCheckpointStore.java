package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;
import java.util.Optional;

/** Keeps cash position checkpoints by code. */
public interface CashPositionCheckpointStore {
    Optional<CashPositionCheckpoint> find(String code);

    void save(CashPositionCheckpoint item);

    boolean remove(String code);

    List<CashPositionCheckpoint> list();
}
