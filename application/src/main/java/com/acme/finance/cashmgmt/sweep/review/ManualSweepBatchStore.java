package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;
import java.util.Optional;

/** Keeps manual sweep batches by code. */
public interface ManualSweepBatchStore {
    Optional<ManualSweepBatch> find(String code);

    void save(ManualSweepBatch item);

    boolean remove(String code);

    List<ManualSweepBatch> list();
}
