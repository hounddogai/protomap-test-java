package com.acme.finance.leasing.remeasurement.window;

import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementScheduleRules {
    private CappedRemeasurementScheduleRules() {}

    public static CappedRemeasurementScheduleValidator defaultCappedRemeasurementScheduleValidator() {
        return new CappedRemeasurementScheduleValidator(
                new ArrayList<>(List.of(
                        new CappedRemeasurementScheduleCodePrefixRule("ACM"),
                        new CappedRemeasurementScheduleTitleLengthRule(32),
                        new CappedRemeasurementScheduleAllowedCodeRule(new ArrayList<>(List.of("scheduled", "regional"))))));
    }
}
