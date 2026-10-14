package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;
import java.util.Optional;

/** Keeps weighted nav checkpoints by code. */
public interface WeightedNavCheckpointStore {
    Optional<WeightedNavCheckpoint> find(String code);

    void save(WeightedNavCheckpoint item);

    boolean remove(String code);

    List<WeightedNavCheckpoint> list();
}
