package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentAdjustmentRules {
    private CommitmentAdjustmentRules() {}

    public static CommitmentAdjustmentValidator defaultCommitmentAdjustmentValidator() {
        return new CommitmentAdjustmentValidator(
                new ArrayList<>(List.of(
                        new CommitmentAdjustmentRequiredNameRule("commitment adjustment needs an entry"),
                        new CommitmentAdjustmentSegmentLengthRule(255),
                        new CommitmentAdjustmentNotesLengthRule(86400))));
    }
}
