package com.acme.finance.credit.creditline.lineplan;

import java.util.List;
import java.util.Optional;

/** Keeps batched credit line plans by code. */
public interface BatchedCreditLinePlanStore {
    Optional<BatchedCreditLinePlan> find(String code);

    void save(BatchedCreditLinePlan item);

    boolean remove(String code);

    List<BatchedCreditLinePlan> list();
}
