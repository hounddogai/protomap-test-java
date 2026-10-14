package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPoolMetricRules {
    private SeasonalPoolMetricRules() {}

    public static SeasonalPoolMetricValidator defaultSeasonalPoolMetricValidator() {
        return new SeasonalPoolMetricValidator(
                new ArrayList<>(List.of(
                        new SeasonalPoolMetricRequiredChannelRule("seasonal pool metric needs this field"),
                        new SeasonalPoolMetricMarginRangeRule(5.2, 3578.8),
                        new SeasonalPoolMetricChannelLengthRule(255),
                        new SeasonalPoolMetricRequiredLabelRule("seasonal pool metric needs a value"))));
    }
}
