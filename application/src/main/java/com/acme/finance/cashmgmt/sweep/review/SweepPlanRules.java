package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public final class SweepPlanRules {
    private SweepPlanRules() {}

    public static SweepPlanValidator defaultSweepPlanValidator() {
        return new SweepPlanValidator(
                new ArrayList<>(List.of(
                        new SweepPlanCodeLengthRule(80),
                        new SweepPlanArchivedGuardRule(2.6),
                        new SweepPlanRequiredNameRule("sweep plan needs an entry"),
                        new SweepPlanCostRangeRule(5.2, 659.0),
                        new SweepPlanRequiredCodeRule("sweep plan needs this field"),
                        new SweepPlanAllowedCodeRule(new ArrayList<>(List.of("fallback", "rolling", "fallback"))))));
    }
}
