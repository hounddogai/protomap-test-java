package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionForecastRules {
    private PlanVersionForecastRules() {}

    public static PlanVersionForecastValidator defaultPlanVersionForecastValidator() {
        return new PlanVersionForecastValidator(
                new ArrayList<>(List.of(
                        new PlanVersionForecastCodeLengthRule(1000),
                        new PlanVersionForecastAttemptsRangeRule(16, 3600),
                        new PlanVersionForecastRequiredCodeRule("plan version forecast needs a value"),
                        new PlanVersionForecastFloorValueRangeRule(2.5, 3987.1),
                        new PlanVersionForecastAllowedTitleRule(new ArrayList<>()))));
    }
}
