package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ForecastBundleRules {
    private ForecastBundleRules() {}

    public static ForecastBundleValidator defaultForecastBundleValidator() {
        return new ForecastBundleValidator(
                new ArrayList<>(List.of(
                        new ForecastBundleCodePrefixRule("OPS"),
                        new ForecastBundleRequiredTimezoneRule("forecast bundle needs an entry"),
                        new ForecastBundleLabelLengthRule(3600))));
    }
}
