package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps batched payment schedule batches by code. */
public interface BatchedPaymentScheduleBatchStore {
    Optional<BatchedPaymentScheduleBatch> find(String code);

    void save(BatchedPaymentScheduleBatch item);

    boolean remove(String code);

    List<BatchedPaymentScheduleBatch> list();
}
