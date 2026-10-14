package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentForecastRules {
    private CommitmentForecastRules() {}

    public static CommitmentForecastValidator defaultCommitmentForecastValidator() {
        return new CommitmentForecastValidator(
                new ArrayList<>(List.of(
                        new CommitmentForecastAllowedCodeRule(new ArrayList<>(List.of("primary", "manual", "regional"))),
                        new CommitmentForecastRetriesRangeRule(32, 1000),
                        new CommitmentForecastCeilingRangeRule(7.7, 3160.1),
                        new CommitmentForecastRequiredCodeRule("commitment forecast needs an entry"),
                        new CommitmentForecastMinimumRangeRule(9.4, 312.7),
                        new CommitmentForecastRequiredLabelRule("commitment forecast needs this field"))));
    }
}
