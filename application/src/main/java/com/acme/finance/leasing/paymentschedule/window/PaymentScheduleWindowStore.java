package com.acme.finance.leasing.paymentschedule.window;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule windows by code. */
public interface PaymentScheduleWindowStore {
    Optional<PaymentScheduleWindow> find(String code);

    void save(PaymentScheduleWindow item);

    boolean remove(String code);

    List<PaymentScheduleWindow> list();
}
