package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.List;

public final class PoolMetricRules {
    private PoolMetricRules() {}

    public static PoolMetricValidator defaultPoolMetricValidator() {
        return new PoolMetricValidator(
                new ArrayList<>(List.of(
                        new PoolMetricRequiredRegionRule("pool metric needs an entry"),
                        new PoolMetricRequiredCodeRule("pool metric needs a value"),
                        new PoolMetricCountryLengthRule(120),
                        new PoolMetricCodePrefixRule("OPS"),
                        new PoolMetricRequiredCountryRule("pool metric needs this field"))));
    }
}
