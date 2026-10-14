package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepAssignmentRules {
    private GlobalSweepAssignmentRules() {}

    public static GlobalSweepAssignmentValidator defaultGlobalSweepAssignmentValidator() {
        return new GlobalSweepAssignmentValidator(
                new ArrayList<>(List.of(
                        new GlobalSweepAssignmentRequiredCodeRule("global sweep assignment needs this field"),
                        new GlobalSweepAssignmentCodeLengthRule(255),
                        new GlobalSweepAssignmentDurationMinutesRangeRule(64, 120),
                        new GlobalSweepAssignmentRequiredTitleRule("global sweep assignment needs this field"))));
    }
}
