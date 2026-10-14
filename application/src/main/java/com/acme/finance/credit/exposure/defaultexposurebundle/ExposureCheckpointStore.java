package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.List;
import java.util.Optional;

/** Keeps exposure checkpoints by code. */
public interface ExposureCheckpointStore {
    Optional<ExposureCheckpoint> find(String code);

    void save(ExposureCheckpoint item);

    boolean remove(String code);

    List<ExposureCheckpoint> list();
}
