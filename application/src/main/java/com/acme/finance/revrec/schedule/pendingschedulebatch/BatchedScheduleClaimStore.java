package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps batched schedule claims by code. */
public interface BatchedScheduleClaimStore {
    Optional<BatchedScheduleClaim> find(String code);

    void save(BatchedScheduleClaim item);

    boolean remove(String code);

    List<BatchedScheduleClaim> list();
}
