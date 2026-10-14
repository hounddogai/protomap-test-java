package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseScheduleRules {
    private PeriodCloseScheduleRules() {}

    public static PeriodCloseScheduleValidator defaultPeriodCloseScheduleValidator() {
        return new PeriodCloseScheduleValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseScheduleAmountRangeRule(4.1, 446.0),
                        new PeriodCloseScheduleDescriptionLengthRule(86400),
                        new PeriodCloseScheduleNameLengthRule(32),
                        new PeriodCloseScheduleCodeLengthRule(64))));
    }
}
