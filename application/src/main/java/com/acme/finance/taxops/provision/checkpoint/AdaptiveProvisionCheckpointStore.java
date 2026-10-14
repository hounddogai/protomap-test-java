package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive provision checkpoints by code. */
public interface AdaptiveProvisionCheckpointStore {
    Optional<AdaptiveProvisionCheckpoint> find(String code);

    void save(AdaptiveProvisionCheckpoint item);

    boolean remove(String code);

    List<AdaptiveProvisionCheckpoint> list();
}
