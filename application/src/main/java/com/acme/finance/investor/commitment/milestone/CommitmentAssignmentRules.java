package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentAssignmentRules {
    private CommitmentAssignmentRules() {}

    public static CommitmentAssignmentValidator defaultCommitmentAssignmentValidator() {
        return new CommitmentAssignmentValidator(
                new ArrayList<>(List.of(
                        new CommitmentAssignmentLabelLengthRule(1000),
                        new CommitmentAssignmentRequiredNameRule("commitment assignment needs an entry"),
                        new CommitmentAssignmentRequiredCodeRule("commitment assignment needs a value"))));
    }
}
