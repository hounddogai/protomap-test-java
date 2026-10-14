package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public final class DriverMetricRules {
    private DriverMetricRules() {}

    public static DriverMetricValidator defaultDriverMetricValidator() {
        return new DriverMetricValidator(
                new ArrayList<>(List.of(
                        new DriverMetricCodePrefixRule("OPS"),
                        new DriverMetricTitleLengthRule(16),
                        new DriverMetricRequiredTitleRule("driver metric needs this field"))));
    }
}
