package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps withholding checkpoints by code. */
public interface WithholdingCheckpointStore {
    Optional<WithholdingCheckpoint> find(String code);

    void save(WithholdingCheckpoint item);

    boolean remove(String code);

    List<WithholdingCheckpoint> list();
}
