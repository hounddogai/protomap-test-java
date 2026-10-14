package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.List;
import java.util.Optional;

/** Keeps pending payment schedule requests by code. */
public interface PendingPaymentScheduleRequestStore {
    Optional<PendingPaymentScheduleRequest> find(String code);

    void save(PendingPaymentScheduleRequest item);

    boolean remove(String code);

    List<PendingPaymentScheduleRequest> list();
}
