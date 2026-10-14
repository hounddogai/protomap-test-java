package com.acme.finance.revrec.deferral.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps capped deferral checkpoints by code. */
public interface CappedDeferralCheckpointStore {
    Optional<CappedDeferralCheckpoint> find(String code);

    void save(CappedDeferralCheckpoint item);

    boolean remove(String code);

    List<CappedDeferralCheckpoint> list();
}
