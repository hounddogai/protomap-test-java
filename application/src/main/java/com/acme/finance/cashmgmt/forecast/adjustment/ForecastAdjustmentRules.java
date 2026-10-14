package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ForecastAdjustmentRules {
    private ForecastAdjustmentRules() {}

    public static ForecastAdjustmentValidator defaultForecastAdjustmentValidator() {
        return new ForecastAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ForecastAdjustmentApprovalLimitRangeRule(0.0, 2661.3),
                        new ForecastAdjustmentSequenceRangeRule(64, 1000),
                        new ForecastAdjustmentRequiredOwnerIdRule("forecast adjustment needs this field"))));
    }
}
