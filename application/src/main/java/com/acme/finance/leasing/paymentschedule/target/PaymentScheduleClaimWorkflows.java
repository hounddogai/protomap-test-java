package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PaymentScheduleClaimWorkflows {
    private PaymentScheduleClaimWorkflows() {}

    public static PaymentScheduleClaimManager newPaymentScheduleClaimManager(PaymentScheduleClaimStore store, Clock clock, Registry flags) {
        return new PaymentScheduleClaimManager(
                store,
                PaymentScheduleClaimRules.defaultPaymentScheduleClaimValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleClaimEngines.defaultPaymentScheduleClaimEngine(flags));
    }
}
