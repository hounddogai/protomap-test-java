package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps strict performance obligation checkpoints by code. */
public interface StrictPerformanceObligationCheckpointStore {
    Optional<StrictPerformanceObligationCheckpoint> find(String code);

    void save(StrictPerformanceObligationCheckpoint item);

    boolean remove(String code);

    List<StrictPerformanceObligationCheckpoint> list();
}
