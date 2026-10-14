package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentPreferenceRules {
    private CommitmentPreferenceRules() {}

    public static CommitmentPreferenceValidator defaultCommitmentPreferenceValidator() {
        return new CommitmentPreferenceValidator(
                new ArrayList<>(List.of(
                        new CommitmentPreferenceRequiredSummaryRule("commitment preference needs this field"),
                        new CommitmentPreferenceAttemptsRangeRule(32, 1000),
                        new CommitmentPreferenceAllowedSummaryRule(new ArrayList<>()),
                        new CommitmentPreferenceRevisionRangeRule(1000, 86400))));
    }
}
