package com.acme.finance.cashmgmt.sweep.batch;

import java.util.List;
import java.util.Optional;

/** Keeps sweep batches by code. */
public interface SweepBatchStore {
    Optional<SweepBatch> find(String code);

    void save(SweepBatch item);

    boolean remove(String code);

    List<SweepBatch> list();
}
