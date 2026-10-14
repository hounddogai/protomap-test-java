package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps pending payment schedule targets by code. */
public interface PendingPaymentScheduleTargetStore {
    Optional<PendingPaymentScheduleTarget> find(String code);

    void save(PendingPaymentScheduleTarget item);

    boolean remove(String code);

    List<PendingPaymentScheduleTarget> list();
}
