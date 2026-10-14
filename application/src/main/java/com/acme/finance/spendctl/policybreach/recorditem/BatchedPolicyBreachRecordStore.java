package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps batched policy breach records by code. */
public interface BatchedPolicyBreachRecordStore {
    Optional<BatchedPolicyBreachRecord> find(String code);

    void save(BatchedPolicyBreachRecord item);

    boolean remove(String code);

    List<BatchedPolicyBreachRecord> list();
}
