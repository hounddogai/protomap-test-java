package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DistributionTierRules {
    private DistributionTierRules() {}

    public static DistributionTierValidator defaultDistributionTierValidator() {
        return new DistributionTierValidator(
                new ArrayList<>(List.of(
                        new DistributionTierRequiredTitleRule("distribution tier needs a value"),
                        new DistributionTierQuantityRangeRule(16, 120),
                        new DistributionTierChannelLengthRule(86400),
                        new DistributionTierFloorValueRangeRule(4.7, 2274.0),
                        new DistributionTierAllowedChannelRule(new ArrayList<>(List.of("capped", "capped"))))));
    }
}
