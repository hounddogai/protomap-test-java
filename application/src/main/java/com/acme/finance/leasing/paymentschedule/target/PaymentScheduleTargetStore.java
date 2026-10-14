package com.acme.finance.leasing.paymentschedule.target;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule targets by code. */
public interface PaymentScheduleTargetStore {
    Optional<PaymentScheduleTarget> find(String code);

    void save(PaymentScheduleTarget item);

    boolean remove(String code);

    List<PaymentScheduleTarget> list();
}
