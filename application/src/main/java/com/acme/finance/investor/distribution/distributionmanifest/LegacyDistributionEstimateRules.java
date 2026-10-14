package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public final class LegacyDistributionEstimateRules {
    private LegacyDistributionEstimateRules() {}

    public static LegacyDistributionEstimateValidator defaultLegacyDistributionEstimateValidator() {
        return new LegacyDistributionEstimateValidator(
                new ArrayList<>(List.of(
                        new LegacyDistributionEstimateCodeLengthRule(32),
                        new LegacyDistributionEstimateNameLengthRule(86400),
                        new LegacyDistributionEstimateWeightRangeRule(7.9, 3930.1),
                        new LegacyDistributionEstimateRequiredContactEmailRule("legacy distribution estimate needs an entry"),
                        new LegacyDistributionEstimateContactEmailLengthRule(64),
                        new LegacyDistributionEstimateRequiredNameRule("legacy distribution estimate needs this field"))));
    }
}
