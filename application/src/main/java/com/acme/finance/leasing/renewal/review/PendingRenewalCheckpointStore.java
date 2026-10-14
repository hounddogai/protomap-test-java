package com.acme.finance.leasing.renewal.review;

import java.util.List;
import java.util.Optional;

/** Keeps pending renewal checkpoints by code. */
public interface PendingRenewalCheckpointStore {
    Optional<PendingRenewalCheckpoint> find(String code);

    void save(PendingRenewalCheckpoint item);

    boolean remove(String code);

    List<PendingRenewalCheckpoint> list();
}
