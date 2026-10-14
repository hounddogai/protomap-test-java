package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentLedgerRules {
    private CommitmentLedgerRules() {}

    public static CommitmentLedgerValidator defaultCommitmentLedgerValidator() {
        return new CommitmentLedgerValidator(
                new ArrayList<>(List.of(
                        new CommitmentLedgerRevisionRangeRule(16, 80),
                        new CommitmentLedgerAllowedCodeRule(new ArrayList<>(List.of("manual", "lenient"))),
                        new CommitmentLedgerCodeLengthRule(16),
                        new CommitmentLedgerRequiredTitleRule("commitment ledger needs an entry"))));
    }
}
