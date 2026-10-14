package com.acme.finance.revrec.deferral.window;

import java.util.List;
import java.util.Optional;

/** Keeps pending deferral checkpoints by code. */
public interface PendingDeferralCheckpointStore {
    Optional<PendingDeferralCheckpoint> find(String code);

    void save(PendingDeferralCheckpoint item);

    boolean remove(String code);

    List<PendingDeferralCheckpoint> list();
}
