package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentTierRules {
    private CommitmentTierRules() {}

    public static CommitmentTierValidator defaultCommitmentTierValidator() {
        return new CommitmentTierValidator(
                new ArrayList<>(List.of(
                        new CommitmentTierEndsAtRangeRule(16, 1000),
                        new CommitmentTierRequiredCodeRule("commitment tier needs a value"),
                        new CommitmentTierSequenceRangeRule(255, 3600))));
    }
}
