package com.acme.finance.revrec.schedule.metric;

import java.util.List;
import java.util.Optional;

/** Keeps batched schedule ledgers by code. */
public interface BatchedScheduleLedgerStore {
    Optional<BatchedScheduleLedger> find(String code);

    void save(BatchedScheduleLedger item);

    boolean remove(String code);

    List<BatchedScheduleLedger> list();
}
