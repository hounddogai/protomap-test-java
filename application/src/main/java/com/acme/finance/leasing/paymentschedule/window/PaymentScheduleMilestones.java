package com.acme.finance.leasing.paymentschedule.window;

import java.util.HashMap;

public final class PaymentScheduleMilestones {
    private PaymentScheduleMilestones() {}

    /** Starts a payment schedule milestone in status open. */
    public static PaymentScheduleMilestone newPaymentScheduleMilestone(String code, String label) {
        return new PaymentScheduleMilestone(
                code,
                label,
                0.0,
                new HashMap<>(),
                "",
                0.0,
                "",
                0,
                0,
                0,
                0,
                PaymentScheduleMilestoneStatus.OPEN);
    }
}
