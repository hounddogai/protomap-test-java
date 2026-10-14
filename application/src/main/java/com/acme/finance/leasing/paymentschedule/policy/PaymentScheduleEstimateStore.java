package com.acme.finance.leasing.paymentschedule.policy;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule estimates by code. */
public interface PaymentScheduleEstimateStore {
    Optional<PaymentScheduleEstimate> find(String code);

    void save(PaymentScheduleEstimate item);

    boolean remove(String code);

    List<PaymentScheduleEstimate> list();
}
