package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentProfileRules {
    private CommitmentProfileRules() {}

    public static CommitmentProfileValidator defaultCommitmentProfileValidator() {
        return new CommitmentProfileValidator(
                new ArrayList<>(List.of(
                        new CommitmentProfileReviewerLengthRule(64),
                        new CommitmentProfileRequiredReviewerRule("commitment profile needs an entry"),
                        new CommitmentProfileStartsAtRangeRule(120, 1000),
                        new CommitmentProfileRequiredSegmentRule("commitment profile needs a value"))));
    }
}
