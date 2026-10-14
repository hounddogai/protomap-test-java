package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class TieredRemeasurementMetricRules {
    private TieredRemeasurementMetricRules() {}

    public static TieredRemeasurementMetricValidator defaultTieredRemeasurementMetricValidator() {
        return new TieredRemeasurementMetricValidator(
                new ArrayList<>(List.of(
                        new TieredRemeasurementMetricNameLengthRule(1000),
                        new TieredRemeasurementMetricCodePrefixRule("Q"),
                        new TieredRemeasurementMetricQuantityRangeRule(16, 1000),
                        new TieredRemeasurementMetricRequiredNameRule("tiered remeasurement metric needs this field"),
                        new TieredRemeasurementMetricReviewerLengthRule(64),
                        new TieredRemeasurementMetricCodeLengthRule(86400))));
    }
}
