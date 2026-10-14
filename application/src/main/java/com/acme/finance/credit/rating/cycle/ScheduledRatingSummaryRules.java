package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRatingSummaryRules {
    private ScheduledRatingSummaryRules() {}

    public static ScheduledRatingSummaryValidator defaultScheduledRatingSummaryValidator() {
        return new ScheduledRatingSummaryValidator(
                new ArrayList<>(List.of(
                        new ScheduledRatingSummaryGlAccountLengthRule(32),
                        new ScheduledRatingSummaryRatioRangeRule(9.6, 328.1),
                        new ScheduledRatingSummaryCounterpartyLengthRule(120),
                        new ScheduledRatingSummaryAllowedGlAccountRule(new ArrayList<>(List.of("default", "rolling"))),
                        new ScheduledRatingSummaryRequiredNameRule("scheduled rating summary needs this field"))));
    }
}
