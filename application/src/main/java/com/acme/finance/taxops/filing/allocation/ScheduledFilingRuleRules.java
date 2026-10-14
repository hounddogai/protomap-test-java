package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingRuleRules {
    private ScheduledFilingRuleRules() {}

    public static ScheduledFilingRuleValidator defaultScheduledFilingRuleValidator() {
        return new ScheduledFilingRuleValidator(
                new ArrayList<>(List.of(
                        new ScheduledFilingRuleNotesLengthRule(86400),
                        new ScheduledFilingRuleAllowedTitleRule(new ArrayList<>(List.of("regional", "rolling", "seasonal"))),
                        new ScheduledFilingRuleRequiredNotesRule("scheduled filing rule needs an entry"),
                        new ScheduledFilingRuleRequiredCategoryRule("scheduled filing rule needs this field"),
                        new ScheduledFilingRuleBookingDateRangeRule(16, 32))));
    }
}
