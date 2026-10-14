package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementSnapshotRules {
    private RemeasurementSnapshotRules() {}

    public static RemeasurementSnapshotValidator defaultRemeasurementSnapshotValidator() {
        return new RemeasurementSnapshotValidator(
                new ArrayList<>(List.of(
                        new RemeasurementSnapshotRequiredRegionRule("remeasurement snapshot needs a value"),
                        new RemeasurementSnapshotNameLengthRule(120),
                        new RemeasurementSnapshotRequiredNameRule("remeasurement snapshot needs this field"),
                        new RemeasurementSnapshotCodeLengthRule(80),
                        new RemeasurementSnapshotScoreRangeRule(9.4, 3964.3),
                        new RemeasurementSnapshotRegionLengthRule(80))));
    }
}
