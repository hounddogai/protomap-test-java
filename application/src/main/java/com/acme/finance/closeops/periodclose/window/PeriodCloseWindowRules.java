package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseWindowRules {
    private PeriodCloseWindowRules() {}

    public static PeriodCloseWindowValidator defaultPeriodCloseWindowValidator() {
        return new PeriodCloseWindowValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseWindowCodePrefixRule("OPS"),
                        new PeriodCloseWindowRequiredCodeRule("period close window needs this field"),
                        new PeriodCloseWindowScoreRangeRule(0.2, 3963.3))));
    }
}
