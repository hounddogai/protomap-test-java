package com.acme.finance.taxops.filing.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps batched filing estimates by code. */
public interface BatchedFilingEstimateStore {
    Optional<BatchedFilingEstimate> find(String code);

    void save(BatchedFilingEstimate item);

    boolean remove(String code);

    List<BatchedFilingEstimate> list();
}
