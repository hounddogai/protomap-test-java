package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleSummaryRules {
    private ScheduleSummaryRules() {}

    public static ScheduleSummaryValidator defaultScheduleSummaryValidator() {
        return new ScheduleSummaryValidator(
                new ArrayList<>(List.of(
                        new ScheduleSummaryEndsAtRangeRule(32, 1000),
                        new ScheduleSummaryCodePrefixRule("ACM"),
                        new ScheduleSummaryAllowedLabelRule(new ArrayList<>()),
                        new ScheduleSummaryValueDateRangeRule(80, 1000),
                        new ScheduleSummaryRequiredNameRule("schedule summary needs an entry"))));
    }
}
