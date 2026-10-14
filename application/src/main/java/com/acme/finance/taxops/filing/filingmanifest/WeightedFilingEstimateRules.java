package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public final class WeightedFilingEstimateRules {
    private WeightedFilingEstimateRules() {}

    public static WeightedFilingEstimateValidator defaultWeightedFilingEstimateValidator() {
        return new WeightedFilingEstimateValidator(
                new ArrayList<>(List.of(
                        new WeightedFilingEstimateAllowedSegmentRule(new ArrayList<>()),
                        new WeightedFilingEstimateUpdatedAtRangeRule(255, 1000),
                        new WeightedFilingEstimateCodeLengthRule(32),
                        new WeightedFilingEstimateActiveGuardRule(86400),
                        new WeightedFilingEstimateCodePrefixRule("REF"))));
    }
}
