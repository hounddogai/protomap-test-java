package com.acme.finance.regreport.validation.score;

import java.util.List;
import java.util.Optional;

/** Keeps validation checkpoints by code. */
public interface ValidationCheckpointStore {
    Optional<ValidationCheckpoint> find(String code);

    void save(ValidationCheckpoint item);

    boolean remove(String code);

    List<ValidationCheckpoint> list();
}
