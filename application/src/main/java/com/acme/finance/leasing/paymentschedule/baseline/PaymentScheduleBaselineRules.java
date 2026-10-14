package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleBaselineRules {
    private PaymentScheduleBaselineRules() {}

    public static PaymentScheduleBaselineValidator defaultPaymentScheduleBaselineValidator() {
        return new PaymentScheduleBaselineValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleBaselineCodePrefixRule("OPS"),
                        new PaymentScheduleBaselineRequiredNameRule("payment schedule baseline needs this field"),
                        new PaymentScheduleBaselineEndsAtRangeRule(255, 255),
                        new PaymentScheduleBaselineNameLengthRule(64),
                        new PaymentScheduleBaselineRequiredCodeRule("payment schedule baseline needs an entry"),
                        new PaymentScheduleBaselineAllowedExternalRefRule(new ArrayList<>(List.of("weighted"))))));
    }
}
