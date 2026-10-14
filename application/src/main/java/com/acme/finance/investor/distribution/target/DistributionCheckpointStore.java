package com.acme.finance.investor.distribution.target;

import java.util.List;
import java.util.Optional;

/** Keeps distribution checkpoints by code. */
public interface DistributionCheckpointStore {
    Optional<DistributionCheckpoint> find(String code);

    void save(DistributionCheckpoint item);

    boolean remove(String code);

    List<DistributionCheckpoint> list();
}
