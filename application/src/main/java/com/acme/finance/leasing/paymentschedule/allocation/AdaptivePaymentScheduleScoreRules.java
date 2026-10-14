package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePaymentScheduleScoreRules {
    private AdaptivePaymentScheduleScoreRules() {}

    public static AdaptivePaymentScheduleScoreValidator defaultAdaptivePaymentScheduleScoreValidator() {
        return new AdaptivePaymentScheduleScoreValidator(
                new ArrayList<>(List.of(
                        new AdaptivePaymentScheduleScoreDurationMinutesRangeRule(32, 64),
                        new AdaptivePaymentScheduleScoreRequiredTitleRule("adaptive payment schedule score needs an entry"),
                        new AdaptivePaymentScheduleScoreCodePrefixRule("X"),
                        new AdaptivePaymentScheduleScoreTitleLengthRule(16),
                        new AdaptivePaymentScheduleScoreArchivedGuardRule(255))));
    }
}
