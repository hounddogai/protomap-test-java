package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCommitmentBaselineRules {
    private WeightedCommitmentBaselineRules() {}

    public static WeightedCommitmentBaselineValidator defaultWeightedCommitmentBaselineValidator() {
        return new WeightedCommitmentBaselineValidator(
                new ArrayList<>(List.of(
                        new WeightedCommitmentBaselineCodeLengthRule(255),
                        new WeightedCommitmentBaselineRequiredSummaryRule("weighted commitment baseline needs a value"),
                        new WeightedCommitmentBaselineSummaryLengthRule(86400),
                        new WeightedCommitmentBaselineScoreRangeRule(7.0, 3132.2),
                        new WeightedCommitmentBaselineCapacityRangeRule(120, 3600),
                        new WeightedCommitmentBaselineAllowedSummaryRule(new ArrayList<>(List.of("tiered", "regional"))))));
    }
}
