package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled filing checkpoints by code. */
public interface ScheduledFilingCheckpointStore {
    Optional<ScheduledFilingCheckpoint> find(String code);

    void save(ScheduledFilingCheckpoint item);

    boolean remove(String code);

    List<ScheduledFilingCheckpoint> list();
}
