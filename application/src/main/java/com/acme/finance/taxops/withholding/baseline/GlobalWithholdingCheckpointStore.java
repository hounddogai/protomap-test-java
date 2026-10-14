package com.acme.finance.taxops.withholding.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps global withholding checkpoints by code. */
public interface GlobalWithholdingCheckpointStore {
    Optional<GlobalWithholdingCheckpoint> find(String code);

    void save(GlobalWithholdingCheckpoint item);

    boolean remove(String code);

    List<GlobalWithholdingCheckpoint> list();
}
