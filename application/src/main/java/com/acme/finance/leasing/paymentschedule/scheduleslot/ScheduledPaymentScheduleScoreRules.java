package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPaymentScheduleScoreRules {
    private ScheduledPaymentScheduleScoreRules() {}

    public static ScheduledPaymentScheduleScoreValidator defaultScheduledPaymentScheduleScoreValidator() {
        return new ScheduledPaymentScheduleScoreValidator(
                new ArrayList<>(List.of(
                        new ScheduledPaymentScheduleScoreInterestRateRangeRule(3.2, 2981.5),
                        new ScheduledPaymentScheduleScoreCodeLengthRule(16),
                        new ScheduledPaymentScheduleScoreNameLengthRule(86400),
                        new ScheduledPaymentScheduleScoreLocaleLengthRule(120),
                        new ScheduledPaymentScheduleScoreTaxRateRangeRule(8.6, 4514.1),
                        new ScheduledPaymentScheduleScoreAllowedUnitRule(
                                new ArrayList<>(List.of("scheduled", "weighted", "scheduled"))))));
    }
}
