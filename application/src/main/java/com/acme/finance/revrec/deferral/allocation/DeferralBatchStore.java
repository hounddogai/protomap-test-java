package com.acme.finance.revrec.deferral.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps deferral batches by code. */
public interface DeferralBatchStore {
    Optional<DeferralBatch> find(String code);

    void save(DeferralBatch item);

    boolean remove(String code);

    List<DeferralBatch> list();
}
