package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule allocations by code. */
public interface PaymentScheduleAllocationStore {
    Optional<PaymentScheduleAllocation> find(String code);

    void save(PaymentScheduleAllocation item);

    boolean remove(String code);

    List<PaymentScheduleAllocation> list();
}
