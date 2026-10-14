package com.acme.finance.revrec.deferral.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps global deferral batches by code. */
public interface GlobalDeferralBatchStore {
    Optional<GlobalDeferralBatch> find(String code);

    void save(GlobalDeferralBatch item);

    boolean remove(String code);

    List<GlobalDeferralBatch> list();
}
