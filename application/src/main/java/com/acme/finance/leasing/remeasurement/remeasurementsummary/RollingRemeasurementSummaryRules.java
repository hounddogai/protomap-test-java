package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementSummaryRules {
    private RollingRemeasurementSummaryRules() {}

    public static RollingRemeasurementSummaryValidator defaultRollingRemeasurementSummaryValidator() {
        return new RollingRemeasurementSummaryValidator(
                new ArrayList<>(List.of(
                        new RollingRemeasurementSummaryRequiredLabelRule("rolling remeasurement summary needs a value"),
                        new RollingRemeasurementSummaryCodeLengthRule(32),
                        new RollingRemeasurementSummaryBudgetRangeRule(6.1, 3380.5),
                        new RollingRemeasurementSummaryAllowedLabelRule(new ArrayList<>(List.of("scheduled", "tiered"))),
                        new RollingRemeasurementSummaryVersionRangeRule(32, 64))));
    }
}
