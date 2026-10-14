package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule batches by code. */
public interface PaymentScheduleBatchStore {
    Optional<PaymentScheduleBatch> find(String code);

    void save(PaymentScheduleBatch item);

    boolean remove(String code);

    List<PaymentScheduleBatch> list();
}
