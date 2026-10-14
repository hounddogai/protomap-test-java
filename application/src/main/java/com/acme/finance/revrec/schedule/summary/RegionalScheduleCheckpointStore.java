package com.acme.finance.revrec.schedule.summary;

import java.util.List;
import java.util.Optional;

/** Keeps regional schedule checkpoints by code. */
public interface RegionalScheduleCheckpointStore {
    Optional<RegionalScheduleCheckpoint> find(String code);

    void save(RegionalScheduleCheckpoint item);

    boolean remove(String code);

    List<RegionalScheduleCheckpoint> list();
}
