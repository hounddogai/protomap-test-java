package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPeriodCloseEstimateRules {
    private WeightedPeriodCloseEstimateRules() {}

    public static WeightedPeriodCloseEstimateValidator defaultWeightedPeriodCloseEstimateValidator() {
        return new WeightedPeriodCloseEstimateValidator(
                new ArrayList<>(List.of(
                        new WeightedPeriodCloseEstimateBatchSizeRangeRule(1000, 3600),
                        new WeightedPeriodCloseEstimateTaxRateRangeRule(8.3, 3105.0),
                        new WeightedPeriodCloseEstimateCodePrefixRule("ACM"),
                        new WeightedPeriodCloseEstimateContactEmailLengthRule(255),
                        new WeightedPeriodCloseEstimateRequiredLedgerCodeRule("weighted period close estimate needs this field"),
                        new WeightedPeriodCloseEstimateTitleLengthRule(120))));
    }
}
