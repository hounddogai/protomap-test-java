package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPoolThresholdRules {
    private SeasonalPoolThresholdRules() {}

    public static SeasonalPoolThresholdValidator defaultSeasonalPoolThresholdValidator() {
        return new SeasonalPoolThresholdValidator(
                new ArrayList<>(List.of(
                        new SeasonalPoolThresholdRequiredCounterpartyRule("seasonal pool threshold needs a value"),
                        new SeasonalPoolThresholdRequiredCodeRule("seasonal pool threshold needs a value"),
                        new SeasonalPoolThresholdNameLengthRule(64))));
    }
}
