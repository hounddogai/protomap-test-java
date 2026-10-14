package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementPlanRules {
    private RollingRemeasurementPlanRules() {}

    public static RollingRemeasurementPlanValidator defaultRollingRemeasurementPlanValidator() {
        return new RollingRemeasurementPlanValidator(
                new ArrayList<>(List.of(
                        new RollingRemeasurementPlanFxRateRangeRule(1.8, 1003.9),
                        new RollingRemeasurementPlanTitleLengthRule(64),
                        new RollingRemeasurementPlanRequiredCodeRule("rolling remeasurement plan needs an entry"))));
    }
}
