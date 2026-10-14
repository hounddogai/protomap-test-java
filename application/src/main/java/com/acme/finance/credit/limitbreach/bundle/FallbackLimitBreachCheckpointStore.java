package com.acme.finance.credit.limitbreach.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback limit breach checkpoints by code. */
public interface FallbackLimitBreachCheckpointStore {
    Optional<FallbackLimitBreachCheckpoint> find(String code);

    void save(FallbackLimitBreachCheckpoint item);

    boolean remove(String code);

    List<FallbackLimitBreachCheckpoint> list();
}
