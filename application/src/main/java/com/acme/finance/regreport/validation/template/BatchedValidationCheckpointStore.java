package com.acme.finance.regreport.validation.template;

import java.util.List;
import java.util.Optional;

/** Keeps batched validation checkpoints by code. */
public interface BatchedValidationCheckpointStore {
    Optional<BatchedValidationCheckpoint> find(String code);

    void save(BatchedValidationCheckpoint item);

    boolean remove(String code);

    List<BatchedValidationCheckpoint> list();
}
