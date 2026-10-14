package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public final class DistributionRollupRules {
    private DistributionRollupRules() {}

    public static DistributionRollupValidator defaultDistributionRollupValidator() {
        return new DistributionRollupValidator(
                new ArrayList<>(List.of(
                        new DistributionRollupFxRateRangeRule(5.8, 2663.8),
                        new DistributionRollupCodeLengthRule(255),
                        new DistributionRollupRequiredCodeRule("distribution rollup needs a value"),
                        new DistributionRollupSourceLengthRule(1000),
                        new DistributionRollupWeightRangeRule(2.0, 2495.0),
                        new DistributionRollupSequenceRangeRule(1000, 1000))));
    }
}
