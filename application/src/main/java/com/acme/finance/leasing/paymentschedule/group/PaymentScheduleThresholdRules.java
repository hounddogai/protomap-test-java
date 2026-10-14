package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleThresholdRules {
    private PaymentScheduleThresholdRules() {}

    public static PaymentScheduleThresholdValidator defaultPaymentScheduleThresholdValidator() {
        return new PaymentScheduleThresholdValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleThresholdCodePrefixRule("ACM"),
                        new PaymentScheduleThresholdRequiredTitleRule("payment schedule threshold needs a value"),
                        new PaymentScheduleThresholdLocaleLengthRule(32),
                        new PaymentScheduleThresholdCodeLengthRule(1000),
                        new PaymentScheduleThresholdRequiredLocaleRule("payment schedule threshold needs a value"),
                        new PaymentScheduleThresholdRequiredCodeRule("payment schedule threshold needs this field"))));
    }
}
