package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleGroupRules {
    private PaymentScheduleGroupRules() {}

    public static PaymentScheduleGroupValidator defaultPaymentScheduleGroupValidator() {
        return new PaymentScheduleGroupValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleGroupRequiredCodeRule("payment schedule group needs this field"),
                        new PaymentScheduleGroupLabelLengthRule(80),
                        new PaymentScheduleGroupRequiredReviewerRule("payment schedule group needs this field"),
                        new PaymentScheduleGroupRequiredLabelRule("payment schedule group needs an entry"))));
    }
}
