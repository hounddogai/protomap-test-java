package com.acme.finance.regreport.validation.budget;

import java.util.List;
import java.util.Optional;

/** Keeps weighted validation checkpoints by code. */
public interface WeightedValidationCheckpointStore {
    Optional<WeightedValidationCheckpoint> find(String code);

    void save(WeightedValidationCheckpoint item);

    boolean remove(String code);

    List<WeightedValidationCheckpoint> list();
}
