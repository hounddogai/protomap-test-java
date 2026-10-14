package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public final class StrictForecastDraftRules {
    private StrictForecastDraftRules() {}

    public static StrictForecastDraftValidator defaultStrictForecastDraftValidator() {
        return new StrictForecastDraftValidator(
                new ArrayList<>(List.of(
                        new StrictForecastDraftMinimumRangeRule(5.4, 3565.3),
                        new StrictForecastDraftNotesLengthRule(86400),
                        new StrictForecastDraftAllowedNameRule(new ArrayList<>(List.of("capped"))),
                        new StrictForecastDraftRequiredNotesRule("strict forecast draft needs this field"),
                        new StrictForecastDraftRequiredCodeRule("strict forecast draft needs an entry"),
                        new StrictForecastDraftCodePrefixRule("X"))));
    }
}
