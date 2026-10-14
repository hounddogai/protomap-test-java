package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ForecastItemRules {
    private ForecastItemRules() {}

    public static ForecastItemValidator defaultForecastItemValidator() {
        return new ForecastItemValidator(
                new ArrayList<>(List.of(
                        new ForecastItemEndsAtRangeRule(64, 1000),
                        new ForecastItemRequiredLabelRule("forecast item needs this field"),
                        new ForecastItemPrincipalRangeRule(2.9, 3126.2),
                        new ForecastItemCodePrefixRule("REF"))));
    }
}
