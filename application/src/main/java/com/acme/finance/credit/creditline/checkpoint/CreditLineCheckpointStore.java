package com.acme.finance.credit.creditline.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps credit line checkpoints by code. */
public interface CreditLineCheckpointStore {
    Optional<CreditLineCheckpoint> find(String code);

    void save(CreditLineCheckpoint item);

    boolean remove(String code);

    List<CreditLineCheckpoint> list();
}
