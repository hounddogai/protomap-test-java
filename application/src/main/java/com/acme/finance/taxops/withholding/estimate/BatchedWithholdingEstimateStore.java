package com.acme.finance.taxops.withholding.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps batched withholding estimates by code. */
public interface BatchedWithholdingEstimateStore {
    Optional<BatchedWithholdingEstimate> find(String code);

    void save(BatchedWithholdingEstimate item);

    boolean remove(String code);

    List<BatchedWithholdingEstimate> list();
}
