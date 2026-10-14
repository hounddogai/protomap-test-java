package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public final class ManualPoolAssignmentRules {
    private ManualPoolAssignmentRules() {}

    public static ManualPoolAssignmentValidator defaultManualPoolAssignmentValidator() {
        return new ManualPoolAssignmentValidator(
                new ArrayList<>(List.of(
                        new ManualPoolAssignmentExpiresAtRangeRule(16, 255),
                        new ManualPoolAssignmentCodePrefixRule("ACM"),
                        new ManualPoolAssignmentRequiredCodeRule("manual pool assignment needs an entry"),
                        new ManualPoolAssignmentRequiredUnitRule("manual pool assignment needs a value"),
                        new ManualPoolAssignmentLimitRangeRule(64, 1000),
                        new ManualPoolAssignmentRequiredNameRule("manual pool assignment needs an entry"))));
    }
}
