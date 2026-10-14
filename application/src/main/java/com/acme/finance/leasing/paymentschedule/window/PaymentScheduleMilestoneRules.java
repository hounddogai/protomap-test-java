package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleMilestoneRules {
    private PaymentScheduleMilestoneRules() {}

    public static PaymentScheduleMilestoneValidator defaultPaymentScheduleMilestoneValidator() {
        return new PaymentScheduleMilestoneValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleMilestoneRequiredInvoiceRefRule("payment schedule milestone needs an entry"),
                        new PaymentScheduleMilestoneMinimumRangeRule(0.1, 247.7),
                        new PaymentScheduleMilestoneRequiredCodeRule("payment schedule milestone needs this field"))));
    }
}
