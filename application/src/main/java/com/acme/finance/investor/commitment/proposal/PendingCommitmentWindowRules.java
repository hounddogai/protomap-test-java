package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PendingCommitmentWindowRules {
    private PendingCommitmentWindowRules() {}

    public static PendingCommitmentWindowValidator defaultPendingCommitmentWindowValidator() {
        return new PendingCommitmentWindowValidator(
                new ArrayList<>(List.of(
                        new PendingCommitmentWindowPrincipalRangeRule(6.6, 2818.3),
                        new PendingCommitmentWindowRequiredCounterpartyRule("pending commitment window needs this field"),
                        new PendingCommitmentWindowCategoryLengthRule(120),
                        new PendingCommitmentWindowLabelLengthRule(32),
                        new PendingCommitmentWindowCodePrefixRule("Q"))));
    }
}
