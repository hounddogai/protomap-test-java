package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentBaselineRules {
    private CommitmentBaselineRules() {}

    public static CommitmentBaselineValidator defaultCommitmentBaselineValidator() {
        return new CommitmentBaselineValidator(
                new ArrayList<>(List.of(
                        new CommitmentBaselineTitleLengthRule(120),
                        new CommitmentBaselineInterestRateRangeRule(1.6, 2329.5),
                        new CommitmentBaselineRequiredCodeRule("commitment baseline needs this field"),
                        new CommitmentBaselineRequiredTitleRule("commitment baseline needs this field"),
                        new CommitmentBaselineBatchSizeRangeRule(32, 64),
                        new CommitmentBaselineRequiredGlAccountRule("commitment baseline needs this field"))));
    }
}
