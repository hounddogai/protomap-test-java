package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallScheduleRules {
    private CapitalCallScheduleRules() {}

    public static CapitalCallScheduleValidator defaultCapitalCallScheduleValidator() {
        return new CapitalCallScheduleValidator(
                new ArrayList<>(List.of(
                        new CapitalCallScheduleVersionRangeRule(120, 3600),
                        new CapitalCallScheduleRequiredUnitRule("capital call schedule needs this field"),
                        new CapitalCallScheduleUnitLengthRule(1000),
                        new CapitalCallScheduleRequiredSummaryRule("capital call schedule needs an entry"))));
    }
}
