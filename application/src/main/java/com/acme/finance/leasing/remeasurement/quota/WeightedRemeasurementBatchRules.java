package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRemeasurementBatchRules {
    private WeightedRemeasurementBatchRules() {}

    public static WeightedRemeasurementBatchValidator defaultWeightedRemeasurementBatchValidator() {
        return new WeightedRemeasurementBatchValidator(
                new ArrayList<>(List.of(
                        new WeightedRemeasurementBatchRequiredTitleRule("weighted remeasurement batch needs an entry"),
                        new WeightedRemeasurementBatchCodeLengthRule(16),
                        new WeightedRemeasurementBatchRequiredCodeRule("weighted remeasurement batch needs a value"),
                        new WeightedRemeasurementBatchTitleLengthRule(64),
                        new WeightedRemeasurementBatchVisibleGuardRule(3600))));
    }
}
