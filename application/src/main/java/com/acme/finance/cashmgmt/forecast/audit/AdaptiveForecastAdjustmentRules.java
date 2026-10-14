package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveForecastAdjustmentRules {
    private AdaptiveForecastAdjustmentRules() {}

    public static AdaptiveForecastAdjustmentValidator defaultAdaptiveForecastAdjustmentValidator() {
        return new AdaptiveForecastAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveForecastAdjustmentCodePrefixRule("X"),
                        new AdaptiveForecastAdjustmentUpdatedAtRangeRule(255, 3600),
                        new AdaptiveForecastAdjustmentRequiredSummaryRule("adaptive forecast adjustment needs a value"))));
    }
}
