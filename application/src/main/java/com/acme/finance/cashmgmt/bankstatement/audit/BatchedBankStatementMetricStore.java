package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;
import java.util.Optional;

/** Keeps batched bank statement metrics by code. */
public interface BatchedBankStatementMetricStore {
    Optional<BatchedBankStatementMetric> find(String code);

    void save(BatchedBankStatementMetric item);

    boolean remove(String code);

    List<BatchedBankStatementMetric> list();
}
