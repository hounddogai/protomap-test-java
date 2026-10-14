package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AccrualScheduleRules {
    private AccrualScheduleRules() {}

    public static AccrualScheduleValidator defaultAccrualScheduleValidator() {
        return new AccrualScheduleValidator(
                new ArrayList<>(List.of(
                        new AccrualScheduleRequiredTitleRule("accrual schedule needs this field"),
                        new AccrualScheduleAllowedNotesRule(new ArrayList<>(List.of("legacy", "manual"))),
                        new AccrualScheduleNotesLengthRule(86400))));
    }
}
