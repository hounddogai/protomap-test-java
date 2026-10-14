package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentScoreRules {
    private CommitmentScoreRules() {}

    public static CommitmentScoreValidator defaultCommitmentScoreValidator() {
        return new CommitmentScoreValidator(
                new ArrayList<>(List.of(
                        new CommitmentScoreRequiredCodeRule("commitment score needs a value"),
                        new CommitmentScoreCodePrefixRule("REF"),
                        new CommitmentScoreCostCenterLengthRule(64))));
    }
}
