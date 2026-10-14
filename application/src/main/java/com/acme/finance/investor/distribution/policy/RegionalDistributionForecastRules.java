package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public final class RegionalDistributionForecastRules {
    private RegionalDistributionForecastRules() {}

    public static RegionalDistributionForecastValidator defaultRegionalDistributionForecastValidator() {
        return new RegionalDistributionForecastValidator(
                new ArrayList<>(List.of(
                        new RegionalDistributionForecastTitleLengthRule(32),
                        new RegionalDistributionForecastRequiredCodeRule("regional distribution forecast needs a value"),
                        new RegionalDistributionForecastRequiredChecksumRule("regional distribution forecast needs an entry"),
                        new RegionalDistributionForecastContactEmailLengthRule(86400))));
    }
}
