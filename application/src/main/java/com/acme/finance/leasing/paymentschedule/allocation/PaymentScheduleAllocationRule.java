package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.List;

/** A rule a payment schedule allocation must pass. Check returns its problems, or none. */
public interface PaymentScheduleAllocationRule {
    List<String> check(PaymentScheduleAllocation item);
}
