package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach checkpoints by code. */
public interface LimitBreachCheckpointStore {
    Optional<LimitBreachCheckpoint> find(String code);

    void save(LimitBreachCheckpoint item);

    boolean remove(String code);

    List<LimitBreachCheckpoint> list();
}
