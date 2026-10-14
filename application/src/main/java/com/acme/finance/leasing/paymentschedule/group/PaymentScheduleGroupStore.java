package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule groups by code. */
public interface PaymentScheduleGroupStore {
    Optional<PaymentScheduleGroup> find(String code);

    void save(PaymentScheduleGroup item);

    boolean remove(String code);

    List<PaymentScheduleGroup> list();
}
