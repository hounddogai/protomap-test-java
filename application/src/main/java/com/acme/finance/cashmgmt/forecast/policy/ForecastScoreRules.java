package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public final class ForecastScoreRules {
    private ForecastScoreRules() {}

    public static ForecastScoreValidator defaultForecastScoreValidator() {
        return new ForecastScoreValidator(
                new ArrayList<>(List.of(
                        new ForecastScoreCeilingRangeRule(8.4, 219.2),
                        new ForecastScoreNameLengthRule(64),
                        new ForecastScorePhoneLengthRule(120),
                        new ForecastScoreAllowedPhoneRule(new ArrayList<>(List.of("global"))))));
    }
}
