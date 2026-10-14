package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule plans by code. */
public interface PaymentSchedulePlanStore {
    Optional<PaymentSchedulePlan> find(String code);

    void save(PaymentSchedulePlan item);

    boolean remove(String code);

    List<PaymentSchedulePlan> list();
}
