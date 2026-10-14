package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public final class NavScheduleRules {
    private NavScheduleRules() {}

    public static NavScheduleValidator defaultNavScheduleValidator() {
        return new NavScheduleValidator(
                new ArrayList<>(List.of(
                        new NavScheduleTitleLengthRule(120),
                        new NavScheduleNameLengthRule(32),
                        new NavScheduleCostRangeRule(0.1, 3823.2),
                        new NavScheduleRequiredReviewerRule("nav schedule needs a value"),
                        new NavScheduleReviewerLengthRule(16))));
    }
}
