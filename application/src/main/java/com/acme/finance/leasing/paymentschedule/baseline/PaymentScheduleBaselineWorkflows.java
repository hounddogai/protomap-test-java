package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleBaselineWorkflows {
    private PaymentScheduleBaselineWorkflows() {}

    public static PaymentScheduleBaselineManager newPaymentScheduleBaselineManager(PaymentScheduleBaselineStore store, Clock clock) {
        return new PaymentScheduleBaselineManager(
                store,
                PaymentScheduleBaselineRules.defaultPaymentScheduleBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
