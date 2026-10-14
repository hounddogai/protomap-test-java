package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps primary schedule batches by code. */
public interface PrimaryScheduleBatchStore {
    Optional<PrimaryScheduleBatch> find(String code);

    void save(PrimaryScheduleBatch item);

    boolean remove(String code);

    List<PrimaryScheduleBatch> list();
}
