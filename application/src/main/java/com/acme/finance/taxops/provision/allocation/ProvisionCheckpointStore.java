package com.acme.finance.taxops.provision.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps provision checkpoints by code. */
public interface ProvisionCheckpointStore {
    Optional<ProvisionCheckpoint> find(String code);

    void save(ProvisionCheckpoint item);

    boolean remove(String code);

    List<ProvisionCheckpoint> list();
}
