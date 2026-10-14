package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseScoreRules {
    private PeriodCloseScoreRules() {}

    public static PeriodCloseScoreValidator defaultPeriodCloseScoreValidator() {
        return new PeriodCloseScoreValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseScoreGraceDaysRangeRule(255, 255),
                        new PeriodCloseScoreAllowedNameRule(new ArrayList<>(List.of("adaptive", "adaptive", "fallback"))),
                        new PeriodCloseScoreNameLengthRule(16),
                        new PeriodCloseScoreRequiredCodeRule("period close score needs this field"))));
    }
}
