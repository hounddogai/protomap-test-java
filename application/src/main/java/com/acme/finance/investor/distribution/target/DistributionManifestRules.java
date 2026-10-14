package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public final class DistributionManifestRules {
    private DistributionManifestRules() {}

    public static DistributionManifestValidator defaultDistributionManifestValidator() {
        return new DistributionManifestValidator(
                new ArrayList<>(List.of(
                        new DistributionManifestFxRateRangeRule(1.3, 1255.4),
                        new DistributionManifestFiscalPeriodLengthRule(120),
                        new DistributionManifestTenorDaysRangeRule(255, 1000),
                        new DistributionManifestRequiredCodeRule("distribution manifest needs an entry"))));
    }
}
