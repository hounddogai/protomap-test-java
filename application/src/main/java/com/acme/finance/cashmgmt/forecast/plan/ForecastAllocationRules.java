package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public final class ForecastAllocationRules {
    private ForecastAllocationRules() {}

    public static ForecastAllocationValidator defaultForecastAllocationValidator() {
        return new ForecastAllocationValidator(
                new ArrayList<>(List.of(
                        new ForecastAllocationCountryLengthRule(255),
                        new ForecastAllocationFloorValueRangeRule(0.4, 3016.6),
                        new ForecastAllocationDurationMinutesRangeRule(80, 1000),
                        new ForecastAllocationTitleLengthRule(32),
                        new ForecastAllocationRequiredCountryRule("forecast allocation needs an entry"),
                        new ForecastAllocationLocaleLengthRule(64))));
    }
}
