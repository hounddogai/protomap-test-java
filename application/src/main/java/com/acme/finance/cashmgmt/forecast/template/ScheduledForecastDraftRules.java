package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledForecastDraftRules {
    private ScheduledForecastDraftRules() {}

    public static ScheduledForecastDraftValidator defaultScheduledForecastDraftValidator() {
        return new ScheduledForecastDraftValidator(
                new ArrayList<>(List.of(
                        new ScheduledForecastDraftCapacityRangeRule(120, 120),
                        new ScheduledForecastDraftArchivedGuardRule(3.5),
                        new ScheduledForecastDraftScoreRangeRule(0.9, 4670.8),
                        new ScheduledForecastDraftRequiredNameRule("scheduled forecast draft needs an entry"),
                        new ScheduledForecastDraftRequiredSegmentRule("scheduled forecast draft needs an entry"),
                        new ScheduledForecastDraftFiscalPeriodLengthRule(86400))));
    }
}
