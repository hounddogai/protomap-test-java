package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleAllocationWorkflows {
    private PaymentScheduleAllocationWorkflows() {}

    public static PaymentScheduleAllocationManager newPaymentScheduleAllocationManager(PaymentScheduleAllocationStore store, Clock clock) {
        return new PaymentScheduleAllocationManager(
                store,
                PaymentScheduleAllocationRules.defaultPaymentScheduleAllocationValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleAllocationEngines.defaultPaymentScheduleAllocationEngine());
    }
}
