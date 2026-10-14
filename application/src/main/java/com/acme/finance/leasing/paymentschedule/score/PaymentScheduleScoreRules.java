package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleScoreRules {
    private PaymentScheduleScoreRules() {}

    public static PaymentScheduleScoreValidator defaultPaymentScheduleScoreValidator() {
        return new PaymentScheduleScoreValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleScoreRequiredFiscalPeriodRule("payment schedule score needs a value"),
                        new PaymentScheduleScoreRequiredPhoneRule("payment schedule score needs this field"),
                        new PaymentScheduleScoreArchivedGuardRule(3.2),
                        new PaymentScheduleScorePhoneLengthRule(16))));
    }
}
