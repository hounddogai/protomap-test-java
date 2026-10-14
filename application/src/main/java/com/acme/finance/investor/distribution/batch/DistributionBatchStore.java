package com.acme.finance.investor.distribution.batch;

import java.util.List;
import java.util.Optional;

/** Keeps distribution batches by code. */
public interface DistributionBatchStore {
    Optional<DistributionBatch> find(String code);

    void save(DistributionBatch item);

    boolean remove(String code);

    List<DistributionBatch> list();
}
