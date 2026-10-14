package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule cycles by code. */
public interface PaymentScheduleCycleStore {
    Optional<PaymentScheduleCycle> find(String code);

    void save(PaymentScheduleCycle item);

    boolean remove(String code);

    List<PaymentScheduleCycle> list();
}
