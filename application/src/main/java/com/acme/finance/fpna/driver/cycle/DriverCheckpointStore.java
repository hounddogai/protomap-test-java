package com.acme.finance.fpna.driver.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps driver checkpoints by code. */
public interface DriverCheckpointStore {
    Optional<DriverCheckpoint> find(String code);

    void save(DriverCheckpoint item);

    boolean remove(String code);

    List<DriverCheckpoint> list();
}
