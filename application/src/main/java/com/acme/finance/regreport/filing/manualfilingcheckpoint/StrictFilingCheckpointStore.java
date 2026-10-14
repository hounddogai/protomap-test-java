package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.List;
import java.util.Optional;

/** Keeps strict filing checkpoints by code. */
public interface StrictFilingCheckpointStore {
    Optional<StrictFilingCheckpoint> find(String code);

    void save(StrictFilingCheckpoint item);

    boolean remove(String code);

    List<StrictFilingCheckpoint> list();
}
