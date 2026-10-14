package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleBudgetRules {
    private ScheduleBudgetRules() {}

    public static ScheduleBudgetValidator defaultScheduleBudgetValidator() {
        return new ScheduleBudgetValidator(
                new ArrayList<>(List.of(
                        new ScheduleBudgetRegionLengthRule(32),
                        new ScheduleBudgetMaximumRangeRule(7.7, 3509.1),
                        new ScheduleBudgetRequiredCodeRule("schedule budget needs an entry"),
                        new ScheduleBudgetAllowedLabelRule(new ArrayList<>(List.of("lenient", "scheduled", "seasonal"))))));
    }
}
