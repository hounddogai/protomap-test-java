package com.acme.finance.taxops.filing.variance;

import java.util.List;
import java.util.Optional;

/** Keeps batched filing baselines by code. */
public interface BatchedFilingBaselineStore {
    Optional<BatchedFilingBaseline> find(String code);

    void save(BatchedFilingBaseline item);

    boolean remove(String code);

    List<BatchedFilingBaseline> list();
}
