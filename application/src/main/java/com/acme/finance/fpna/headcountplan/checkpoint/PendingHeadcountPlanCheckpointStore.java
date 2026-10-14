package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps pending headcount plan checkpoints by code. */
public interface PendingHeadcountPlanCheckpointStore {
    Optional<PendingHeadcountPlanCheckpoint> find(String code);

    void save(PendingHeadcountPlanCheckpoint item);

    boolean remove(String code);

    List<PendingHeadcountPlanCheckpoint> list();
}
