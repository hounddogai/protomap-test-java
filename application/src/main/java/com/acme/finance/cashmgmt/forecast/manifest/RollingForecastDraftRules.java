package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RollingForecastDraftRules {
    private RollingForecastDraftRules() {}

    public static RollingForecastDraftValidator defaultRollingForecastDraftValidator() {
        return new RollingForecastDraftValidator(
                new ArrayList<>(List.of(
                        new RollingForecastDraftTitleLengthRule(255),
                        new RollingForecastDraftWindowDaysRangeRule(120, 86400),
                        new RollingForecastDraftExternalRefLengthRule(1000),
                        new RollingForecastDraftCodeLengthRule(255),
                        new RollingForecastDraftAllowedTitleRule(new ArrayList<>(List.of("batched"))),
                        new RollingForecastDraftRequiredExternalRefRule("rolling forecast draft needs a value"))));
    }
}
