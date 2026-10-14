package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleCycleWorkflows {
    private PaymentScheduleCycleWorkflows() {}

    public static PaymentScheduleCycleService newPaymentScheduleCycleService(PaymentScheduleCycleStore store, Clock clock) {
        return new PaymentScheduleCycleService(
                store,
                PaymentScheduleCycleRules.defaultPaymentScheduleCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
