package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule baselines by code. */
public interface PaymentScheduleBaselineStore {
    Optional<PaymentScheduleBaseline> find(String code);

    void save(PaymentScheduleBaseline item);

    boolean remove(String code);

    List<PaymentScheduleBaseline> list();
}
