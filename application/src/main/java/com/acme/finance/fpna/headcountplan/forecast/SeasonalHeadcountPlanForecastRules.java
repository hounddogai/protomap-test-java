package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalHeadcountPlanForecastRules {
    private SeasonalHeadcountPlanForecastRules() {}

    public static SeasonalHeadcountPlanForecastValidator defaultSeasonalHeadcountPlanForecastValidator() {
        return new SeasonalHeadcountPlanForecastValidator(
                new ArrayList<>(List.of(
                        new SeasonalHeadcountPlanForecastRequiredCountryRule(
                                "seasonal headcount plan forecast needs this field"),
                        new SeasonalHeadcountPlanForecastRequiredNameRule("seasonal headcount plan forecast needs an entry"),
                        new SeasonalHeadcountPlanForecastCodeLengthRule(3600),
                        new SeasonalHeadcountPlanForecastRequiredCodeRule("seasonal headcount plan forecast needs a value"))));
    }
}
