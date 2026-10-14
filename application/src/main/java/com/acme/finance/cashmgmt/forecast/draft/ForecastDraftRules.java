package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public final class ForecastDraftRules {
    private ForecastDraftRules() {}

    public static ForecastDraftValidator defaultForecastDraftValidator() {
        return new ForecastDraftValidator(
                new ArrayList<>(List.of(
                        new ForecastDraftGlAccountLengthRule(32),
                        new ForecastDraftUnitLengthRule(120),
                        new ForecastDraftRequiredLabelRule("forecast draft needs this field"))));
    }
}
