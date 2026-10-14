package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentGroupRules {
    private CommitmentGroupRules() {}

    public static CommitmentGroupValidator defaultCommitmentGroupValidator() {
        return new CommitmentGroupValidator(
                new ArrayList<>(List.of(
                        new CommitmentGroupWindowDaysRangeRule(64, 80),
                        new CommitmentGroupArchivedGuardRule(3600),
                        new CommitmentGroupRequiredCodeRule("commitment group needs an entry"),
                        new CommitmentGroupSegmentLengthRule(64),
                        new CommitmentGroupStartsAtRangeRule(64, 3600))));
    }
}
