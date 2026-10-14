package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule exceptions by code. */
public interface PaymentScheduleExceptionStore {
    Optional<PaymentScheduleException> find(String code);

    void save(PaymentScheduleException item);

    boolean remove(String code);

    List<PaymentScheduleException> list();
}
