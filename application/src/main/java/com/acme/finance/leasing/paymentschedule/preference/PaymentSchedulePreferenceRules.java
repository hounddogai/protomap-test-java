package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public final class PaymentSchedulePreferenceRules {
    private PaymentSchedulePreferenceRules() {}

    public static PaymentSchedulePreferenceValidator defaultPaymentSchedulePreferenceValidator() {
        return new PaymentSchedulePreferenceValidator(
                new ArrayList<>(List.of(
                        new PaymentSchedulePreferenceCodeLengthRule(120),
                        new PaymentSchedulePreferenceLocaleLengthRule(16),
                        new PaymentSchedulePreferenceCodePrefixRule("OPS"))));
    }
}
