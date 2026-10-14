package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public final class DistributionEstimateRules {
    private DistributionEstimateRules() {}

    public static DistributionEstimateValidator defaultDistributionEstimateValidator() {
        return new DistributionEstimateValidator(
                new ArrayList<>(List.of(
                        new DistributionEstimateScoreRangeRule(5.1, 1251.5),
                        new DistributionEstimateBatchSizeRangeRule(80, 86400),
                        new DistributionEstimateCodePrefixRule("X"))));
    }
}
