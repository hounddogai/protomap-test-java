package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule rollups by code. */
public interface PaymentScheduleRollupStore {
    Optional<PaymentScheduleRollup> find(String code);

    void save(PaymentScheduleRollup item);

    boolean remove(String code);

    List<PaymentScheduleRollup> list();
}
