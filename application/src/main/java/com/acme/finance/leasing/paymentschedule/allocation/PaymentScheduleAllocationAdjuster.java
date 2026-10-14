package com.acme.finance.leasing.paymentschedule.allocation;

/** One step of the payment schedule allocation calculation. */
public interface PaymentScheduleAllocationAdjuster {
    String describe();

    double adjust(PaymentScheduleAllocation item, double value);
}
