package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public final class ForecastMilestoneRules {
    private ForecastMilestoneRules() {}

    public static ForecastMilestoneValidator defaultForecastMilestoneValidator() {
        return new ForecastMilestoneValidator(
                new ArrayList<>(List.of(
                        new ForecastMilestoneRequiredReviewerRule("forecast milestone needs an entry"),
                        new ForecastMilestoneCostCenterLengthRule(86400),
                        new ForecastMilestonePrincipalRangeRule(9.8, 3104.2),
                        new ForecastMilestoneWeightRangeRule(0.8, 4550.5),
                        new ForecastMilestoneReviewerLengthRule(64))));
    }
}
