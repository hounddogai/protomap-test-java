package com.acme.finance.leasing.paymentschedule.item;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule items by code. */
public interface PaymentScheduleItemStore {
    Optional<PaymentScheduleItem> find(String code);

    void save(PaymentScheduleItem item);

    boolean remove(String code);

    List<PaymentScheduleItem> list();
}
