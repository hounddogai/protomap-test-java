package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PaymentScheduleGroupWorkflows {
    private PaymentScheduleGroupWorkflows() {}

    public static PaymentScheduleGroupWorkflow newPaymentScheduleGroupWorkflow(PaymentScheduleGroupStore store, Clock clock) {
        return new PaymentScheduleGroupWorkflow(
                store,
                PaymentScheduleGroupRules.defaultPaymentScheduleGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
