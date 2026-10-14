package com.acme.finance.investor.fund.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps batched fund metrics by code. */
public interface BatchedFundMetricStore {
    Optional<BatchedFundMetric> find(String code);

    void save(BatchedFundMetric item);

    boolean remove(String code);

    List<BatchedFundMetric> list();
}
