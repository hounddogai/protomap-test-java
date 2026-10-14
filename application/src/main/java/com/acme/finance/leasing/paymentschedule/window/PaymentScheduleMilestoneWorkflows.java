package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PaymentScheduleMilestoneWorkflows {
    private PaymentScheduleMilestoneWorkflows() {}

    public static PaymentScheduleMilestoneWorkflow newPaymentScheduleMilestoneWorkflow(PaymentScheduleMilestoneStore store, Clock clock, Registry flags) {
        return new PaymentScheduleMilestoneWorkflow(
                store,
                PaymentScheduleMilestoneRules.defaultPaymentScheduleMilestoneValidator(),
                clock,
                new ArrayList<>(),
                PaymentScheduleMilestoneEngines.defaultPaymentScheduleMilestoneEngine(flags));
    }
}
