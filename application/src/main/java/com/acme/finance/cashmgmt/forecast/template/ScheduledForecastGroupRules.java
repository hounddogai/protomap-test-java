package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledForecastGroupRules {
    private ScheduledForecastGroupRules() {}

    public static ScheduledForecastGroupValidator defaultScheduledForecastGroupValidator() {
        return new ScheduledForecastGroupValidator(
                new ArrayList<>(List.of(
                        new ScheduledForecastGroupAllowedLocaleRule(new ArrayList<>(List.of("pending", "lenient"))),
                        new ScheduledForecastGroupLocaleLengthRule(120),
                        new ScheduledForecastGroupRequiredLocaleRule("scheduled forecast group needs an entry"),
                        new ScheduledForecastGroupCodeLengthRule(1000),
                        new ScheduledForecastGroupRequiredFiscalPeriodRule("scheduled forecast group needs an entry"))));
    }
}
