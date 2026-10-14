package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalDistributionTargetRules {
    private SeasonalDistributionTargetRules() {}

    public static SeasonalDistributionTargetValidator defaultSeasonalDistributionTargetValidator() {
        return new SeasonalDistributionTargetValidator(
                new ArrayList<>(List.of(
                        new SeasonalDistributionTargetAllowedGlAccountRule(new ArrayList<>(List.of("adaptive", "weighted"))),
                        new SeasonalDistributionTargetTaxRateRangeRule(8.1, 4333.0),
                        new SeasonalDistributionTargetRequiredCodeRule("seasonal distribution target needs this field"))));
    }
}
