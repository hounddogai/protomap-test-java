package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentTargetRules {
    private CommitmentTargetRules() {}

    public static CommitmentTargetValidator defaultCommitmentTargetValidator() {
        return new CommitmentTargetValidator(
                new ArrayList<>(List.of(
                        new CommitmentTargetSummaryLengthRule(16),
                        new CommitmentTargetRequiredSummaryRule("commitment target needs a value"),
                        new CommitmentTargetRequiredTitleRule("commitment target needs a value"),
                        new CommitmentTargetLedgerCodeLengthRule(86400),
                        new CommitmentTargetAllowedTitleRule(new ArrayList<>()))));
    }
}
