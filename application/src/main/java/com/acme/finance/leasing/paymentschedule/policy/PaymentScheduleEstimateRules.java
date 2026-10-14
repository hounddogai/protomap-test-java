package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleEstimateRules {
    private PaymentScheduleEstimateRules() {}

    public static PaymentScheduleEstimateValidator defaultPaymentScheduleEstimateValidator() {
        return new PaymentScheduleEstimateValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleEstimateVersionRangeRule(64, 3600),
                        new PaymentScheduleEstimateAllowedNameRule(new ArrayList<>(List.of("rolling", "strict"))),
                        new PaymentScheduleEstimateRequiredLabelRule("payment schedule estimate needs an entry"))));
    }
}
