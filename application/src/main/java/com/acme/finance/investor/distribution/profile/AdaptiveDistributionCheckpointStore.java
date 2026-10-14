package com.acme.finance.investor.distribution.profile;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive distribution checkpoints by code. */
public interface AdaptiveDistributionCheckpointStore {
    Optional<AdaptiveDistributionCheckpoint> find(String code);

    void save(AdaptiveDistributionCheckpoint item);

    boolean remove(String code);

    List<AdaptiveDistributionCheckpoint> list();
}
