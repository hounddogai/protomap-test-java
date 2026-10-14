package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ManualPlanVersionForecastRules {
    private ManualPlanVersionForecastRules() {}

    public static ManualPlanVersionForecastValidator defaultManualPlanVersionForecastValidator() {
        return new ManualPlanVersionForecastValidator(
                new ArrayList<>(List.of(
                        new ManualPlanVersionForecastRequiredLedgerCodeRule("manual plan version forecast needs a value"),
                        new ManualPlanVersionForecastStartsAtRangeRule(64, 86400),
                        new ManualPlanVersionForecastRequiredTitleRule("manual plan version forecast needs this field"))));
    }
}
