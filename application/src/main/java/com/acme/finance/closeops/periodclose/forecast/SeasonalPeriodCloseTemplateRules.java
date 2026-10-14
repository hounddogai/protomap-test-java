package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseTemplateRules {
    private SeasonalPeriodCloseTemplateRules() {}

    public static SeasonalPeriodCloseTemplateValidator defaultSeasonalPeriodCloseTemplateValidator() {
        return new SeasonalPeriodCloseTemplateValidator(
                new ArrayList<>(List.of(
                        new SeasonalPeriodCloseTemplateVersionRangeRule(80, 255),
                        new SeasonalPeriodCloseTemplateRequiredDescriptionRule("seasonal period close template needs a value"),
                        new SeasonalPeriodCloseTemplateWindowDaysRangeRule(64, 1000))));
    }
}
