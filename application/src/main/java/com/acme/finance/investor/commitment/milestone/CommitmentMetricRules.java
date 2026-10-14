package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentMetricRules {
    private CommitmentMetricRules() {}

    public static CommitmentMetricValidator defaultCommitmentMetricValidator() {
        return new CommitmentMetricValidator(
                new ArrayList<>(List.of(
                        new CommitmentMetricRequiredTitleRule("commitment metric needs a value"),
                        new CommitmentMetricFxRateRangeRule(6.8, 4183.6),
                        new CommitmentMetricCreatedAtRangeRule(64, 86400))));
    }
}
