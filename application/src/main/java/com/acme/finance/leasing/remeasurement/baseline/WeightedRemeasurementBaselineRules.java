package com.acme.finance.leasing.remeasurement.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRemeasurementBaselineRules {
    private WeightedRemeasurementBaselineRules() {}

    public static WeightedRemeasurementBaselineValidator defaultWeightedRemeasurementBaselineValidator() {
        return new WeightedRemeasurementBaselineValidator(
                new ArrayList<>(List.of(
                        new WeightedRemeasurementBaselineCostRangeRule(3.7, 3775.8),
                        new WeightedRemeasurementBaselineRequiredContactEmailRule(
                                "weighted remeasurement baseline needs this field"),
                        new WeightedRemeasurementBaselinePriorityRangeRule(3600, 86400),
                        new WeightedRemeasurementBaselineCodePrefixRule("REF"),
                        new WeightedRemeasurementBaselineCategoryLengthRule(255),
                        new WeightedRemeasurementBaselineRequiredCategoryRule(
                                "weighted remeasurement baseline needs this field"))));
    }
}
