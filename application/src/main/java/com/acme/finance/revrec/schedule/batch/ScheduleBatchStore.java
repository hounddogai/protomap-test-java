package com.acme.finance.revrec.schedule.batch;

import java.util.List;
import java.util.Optional;

/** Keeps schedule batches by code. */
public interface ScheduleBatchStore {
    Optional<ScheduleBatch> find(String code);

    void save(ScheduleBatch item);

    boolean remove(String code);

    List<ScheduleBatch> list();
}
