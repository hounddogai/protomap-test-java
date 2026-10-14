package com.acme.finance.leasing.paymentschedule.slot;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule requests by code. */
public interface PaymentScheduleRequestStore {
    Optional<PaymentScheduleRequest> find(String code);

    void save(PaymentScheduleRequest item);

    boolean remove(String code);

    List<PaymentScheduleRequest> list();
}
