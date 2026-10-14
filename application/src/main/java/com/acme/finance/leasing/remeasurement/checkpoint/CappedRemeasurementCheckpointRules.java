package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementCheckpointRules {
    private CappedRemeasurementCheckpointRules() {}

    public static CappedRemeasurementCheckpointValidator defaultCappedRemeasurementCheckpointValidator() {
        return new CappedRemeasurementCheckpointValidator(
                new ArrayList<>(List.of(
                        new CappedRemeasurementCheckpointRequiredLabelRule("capped remeasurement checkpoint needs a value"),
                        new CappedRemeasurementCheckpointCodePrefixRule("OPS"),
                        new CappedRemeasurementCheckpointLabelLengthRule(86400),
                        new CappedRemeasurementCheckpointRequiredCodeRule("capped remeasurement checkpoint needs this field"),
                        new CappedRemeasurementCheckpointMinimumRangeRule(5.0, 2973.1))));
    }
}
