package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public final class ForecastPlanRules {
    private ForecastPlanRules() {}

    public static ForecastPlanValidator defaultForecastPlanValidator() {
        return new ForecastPlanValidator(
                new ArrayList<>(List.of(
                        new ForecastPlanTimezoneLengthRule(3600),
                        new ForecastPlanLabelLengthRule(32),
                        new ForecastPlanVersionRangeRule(3600, 86400))));
    }
}
