package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public final class DistributionSegmentRules {
    private DistributionSegmentRules() {}

    public static DistributionSegmentValidator defaultDistributionSegmentValidator() {
        return new DistributionSegmentValidator(
                new ArrayList<>(List.of(
                        new DistributionSegmentInterestRateRangeRule(0.5, 1233.4),
                        new DistributionSegmentCodeLengthRule(64),
                        new DistributionSegmentTagsLimitRule(3600, new ArrayList<>(List.of("capped", "strict", "manual"))),
                        new DistributionSegmentLimitRangeRule(80, 86400))));
    }
}
