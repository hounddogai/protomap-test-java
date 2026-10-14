package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentSchedulePreferenceWorkflows {
    private PaymentSchedulePreferenceWorkflows() {}

    public static PaymentSchedulePreferenceCoordinator newPaymentSchedulePreferenceCoordinator(PaymentSchedulePreferenceStore store, Clock clock) {
        return new PaymentSchedulePreferenceCoordinator(
                store,
                PaymentSchedulePreferenceRules.defaultPaymentSchedulePreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
