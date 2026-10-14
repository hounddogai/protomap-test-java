package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public final class DistributionForecastRules {
    private DistributionForecastRules() {}

    public static DistributionForecastValidator defaultDistributionForecastValidator() {
        return new DistributionForecastValidator(
                new ArrayList<>(List.of(
                        new DistributionForecastMarginRangeRule(2.2, 2268.1),
                        new DistributionForecastAllowedLabelRule(new ArrayList<>(List.of("strict"))),
                        new DistributionForecastRequiredEntityCodeRule("distribution forecast needs this field"),
                        new DistributionForecastPriorityRangeRule(80, 86400),
                        new DistributionForecastNameLengthRule(120),
                        new DistributionForecastRequiredNameRule("distribution forecast needs a value"))));
    }
}
