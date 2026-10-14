package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public final class PendingRemeasurementRollupRules {
    private PendingRemeasurementRollupRules() {}

    public static PendingRemeasurementRollupValidator defaultPendingRemeasurementRollupValidator() {
        return new PendingRemeasurementRollupValidator(
                new ArrayList<>(List.of(
                        new PendingRemeasurementRollupRequiredEntityCodeRule("pending remeasurement rollup needs a value"),
                        new PendingRemeasurementRollupRequiredOwnerIdRule("pending remeasurement rollup needs an entry"),
                        new PendingRemeasurementRollupCodeLengthRule(32),
                        new PendingRemeasurementRollupRateRangeRule(0.8, 100.7),
                        new PendingRemeasurementRollupCodePrefixRule("ACM"))));
    }
}
