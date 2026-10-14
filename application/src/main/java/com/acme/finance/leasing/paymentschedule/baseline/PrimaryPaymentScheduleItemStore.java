package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps primary payment schedule items by code. */
public interface PrimaryPaymentScheduleItemStore {
    Optional<PrimaryPaymentScheduleItem> find(String code);

    void save(PrimaryPaymentScheduleItem item);

    boolean remove(String code);

    List<PrimaryPaymentScheduleItem> list();
}
