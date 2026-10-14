package com.acme.finance.revrec.billing.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled billing checkpoints by code. */
public interface ScheduledBillingCheckpointStore {
    Optional<ScheduledBillingCheckpoint> find(String code);

    void save(ScheduledBillingCheckpoint item);

    boolean remove(String code);

    List<ScheduledBillingCheckpoint> list();
}
