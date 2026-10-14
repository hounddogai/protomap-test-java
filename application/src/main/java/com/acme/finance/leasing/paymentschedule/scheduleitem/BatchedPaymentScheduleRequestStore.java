package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.List;
import java.util.Optional;

/** Keeps batched payment schedule requests by code. */
public interface BatchedPaymentScheduleRequestStore {
    Optional<BatchedPaymentScheduleRequest> find(String code);

    void save(BatchedPaymentScheduleRequest item);

    boolean remove(String code);

    List<BatchedPaymentScheduleRequest> list();
}
