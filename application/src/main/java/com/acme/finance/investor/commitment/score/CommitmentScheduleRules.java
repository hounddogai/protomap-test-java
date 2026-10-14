package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentScheduleRules {
    private CommitmentScheduleRules() {}

    public static CommitmentScheduleValidator defaultCommitmentScheduleValidator() {
        return new CommitmentScheduleValidator(
                new ArrayList<>(List.of(
                        new CommitmentScheduleScoreRangeRule(3.7, 4888.3),
                        new CommitmentScheduleCostRangeRule(4.3, 4543.1),
                        new CommitmentScheduleCodePrefixRule("Q"),
                        new CommitmentScheduleNameLengthRule(80),
                        new CommitmentScheduleEndsAtRangeRule(255, 86400),
                        new CommitmentScheduleRequiredNameRule("commitment schedule needs an entry"))));
    }
}
