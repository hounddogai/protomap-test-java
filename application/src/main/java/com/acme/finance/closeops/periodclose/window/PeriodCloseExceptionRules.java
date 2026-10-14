package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseExceptionRules {
    private PeriodCloseExceptionRules() {}

    public static PeriodCloseExceptionValidator defaultPeriodCloseExceptionValidator() {
        return new PeriodCloseExceptionValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseExceptionTitleLengthRule(255),
                        new PeriodCloseExceptionCategoryLengthRule(86400),
                        new PeriodCloseExceptionAllowedCategoryRule(new ArrayList<>(List.of("primary", "capped", "default"))),
                        new PeriodCloseExceptionCodePrefixRule("X"),
                        new PeriodCloseExceptionGraceDaysRangeRule(16, 120))));
    }
}
