package com.acme.finance.spendctl.policybreach.batch;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach batches by code. */
public interface PolicyBreachBatchStore {
    Optional<PolicyBreachBatch> find(String code);

    void save(PolicyBreachBatch item);

    boolean remove(String code);

    List<PolicyBreachBatch> list();
}
