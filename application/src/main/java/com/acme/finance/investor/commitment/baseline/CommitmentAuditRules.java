package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentAuditRules {
    private CommitmentAuditRules() {}

    public static CommitmentAuditValidator defaultCommitmentAuditValidator() {
        return new CommitmentAuditValidator(
                new ArrayList<>(List.of(
                        new CommitmentAuditRateRangeRule(5.9, 2635.1),
                        new CommitmentAuditUnitLengthRule(16),
                        new CommitmentAuditAllowedNotesRule(new ArrayList<>(List.of("weighted", "seasonal"))),
                        new CommitmentAuditCodeLengthRule(16),
                        new CommitmentAuditDurationMinutesRangeRule(32, 64),
                        new CommitmentAuditMaximumRangeRule(3.1, 113.5))));
    }
}
