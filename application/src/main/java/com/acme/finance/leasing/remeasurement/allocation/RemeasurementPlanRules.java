package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementPlanRules {
    private RemeasurementPlanRules() {}

    public static RemeasurementPlanValidator defaultRemeasurementPlanValidator() {
        return new RemeasurementPlanValidator(
                new ArrayList<>(List.of(
                        new RemeasurementPlanPrincipalRangeRule(1.5, 1851.6),
                        new RemeasurementPlanCodePrefixRule("Q"),
                        new RemeasurementPlanEntityCodeLengthRule(32),
                        new RemeasurementPlanRequiredTitleRule("remeasurement plan needs this field"),
                        new RemeasurementPlanVisibleGuardRule(7.5))));
    }
}
