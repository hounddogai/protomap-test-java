package com.acme.finance.revrec.performanceobligation.preference;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation checkpoints by code. */
public interface PerformanceObligationCheckpointStore {
    Optional<PerformanceObligationCheckpoint> find(String code);

    void save(PerformanceObligationCheckpoint item);

    boolean remove(String code);

    List<PerformanceObligationCheckpoint> list();
}
