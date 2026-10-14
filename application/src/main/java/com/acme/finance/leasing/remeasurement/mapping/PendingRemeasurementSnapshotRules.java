package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PendingRemeasurementSnapshotRules {
    private PendingRemeasurementSnapshotRules() {}

    public static PendingRemeasurementSnapshotValidator defaultPendingRemeasurementSnapshotValidator() {
        return new PendingRemeasurementSnapshotValidator(
                new ArrayList<>(List.of(
                        new PendingRemeasurementSnapshotSummaryLengthRule(32),
                        new PendingRemeasurementSnapshotInterestRateRangeRule(3.5, 3563.6),
                        new PendingRemeasurementSnapshotRequiredSummaryRule("pending remeasurement snapshot needs this field"),
                        new PendingRemeasurementSnapshotRequiredCodeRule("pending remeasurement snapshot needs a value"))));
    }
}
