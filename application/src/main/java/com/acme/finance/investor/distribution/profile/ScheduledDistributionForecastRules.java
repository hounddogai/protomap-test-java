package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledDistributionForecastRules {
    private ScheduledDistributionForecastRules() {}

    public static ScheduledDistributionForecastValidator defaultScheduledDistributionForecastValidator() {
        return new ScheduledDistributionForecastValidator(
                new ArrayList<>(List.of(
                        new ScheduledDistributionForecastNotesLengthRule(255),
                        new ScheduledDistributionForecastAllowedNotesRule(new ArrayList<>(List.of("rolling"))),
                        new ScheduledDistributionForecastRequiredTitleRule("scheduled distribution forecast needs a value"))));
    }
}
