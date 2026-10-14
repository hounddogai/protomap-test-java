package com.acme.finance.leasing.paymentschedule.target;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule claims by code. */
public interface PaymentScheduleClaimStore {
    Optional<PaymentScheduleClaim> find(String code);

    void save(PaymentScheduleClaim item);

    boolean remove(String code);

    List<PaymentScheduleClaim> list();
}
