package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PaymentScheduleExceptionWorkflows {
    private PaymentScheduleExceptionWorkflows() {}

    public static PaymentScheduleExceptionWorkflow newPaymentScheduleExceptionWorkflow(PaymentScheduleExceptionStore store, Clock clock, Registry flags) {
        return new PaymentScheduleExceptionWorkflow(
                store,
                PaymentScheduleExceptionRules.defaultPaymentScheduleExceptionValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleExceptionEngines.defaultPaymentScheduleExceptionEngine(flags));
    }
}
