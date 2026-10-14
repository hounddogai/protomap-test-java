package com.acme.finance.leasing.paymentschedule.window;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPaymentScheduleScoreRules {
    private GlobalPaymentScheduleScoreRules() {}

    public static GlobalPaymentScheduleScoreValidator defaultGlobalPaymentScheduleScoreValidator() {
        return new GlobalPaymentScheduleScoreValidator(
                new ArrayList<>(List.of(
                        new GlobalPaymentScheduleScoreCodeLengthRule(80),
                        new GlobalPaymentScheduleScoreSequenceRangeRule(1000, 3600),
                        new GlobalPaymentScheduleScoreTaxRateRangeRule(4.7, 4633.1),
                        new GlobalPaymentScheduleScoreRequiredLocaleRule("global payment schedule score needs this field"),
                        new GlobalPaymentScheduleScoreCodePrefixRule("REF"),
                        new GlobalPaymentScheduleScoreRequiredCodeRule("global payment schedule score needs a value"))));
    }
}
