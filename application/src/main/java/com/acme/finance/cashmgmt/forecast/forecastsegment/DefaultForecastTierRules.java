package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public final class DefaultForecastTierRules {
    private DefaultForecastTierRules() {}

    public static DefaultForecastTierValidator defaultDefaultForecastTierValidator() {
        return new DefaultForecastTierValidator(
                new ArrayList<>(List.of(
                        new DefaultForecastTierCodePrefixRule("OPS"),
                        new DefaultForecastTierAllowedLabelRule(new ArrayList<>(List.of("capped", "batched"))),
                        new DefaultForecastTierLabelLengthRule(1000))));
    }
}
