package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps batched period close claims by code. */
public interface BatchedPeriodCloseClaimStore {
    Optional<BatchedPeriodCloseClaim> find(String code);

    void save(BatchedPeriodCloseClaim item);

    boolean remove(String code);

    List<BatchedPeriodCloseClaim> list();
}
