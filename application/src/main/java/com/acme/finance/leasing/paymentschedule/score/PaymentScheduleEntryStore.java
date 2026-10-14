package com.acme.finance.leasing.paymentschedule.score;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule entries by code. */
public interface PaymentScheduleEntryStore {
    Optional<PaymentScheduleEntry> find(String code);

    void save(PaymentScheduleEntry item);

    boolean remove(String code);

    List<PaymentScheduleEntry> list();
}
