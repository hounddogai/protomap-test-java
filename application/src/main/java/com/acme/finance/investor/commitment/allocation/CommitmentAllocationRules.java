package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentAllocationRules {
    private CommitmentAllocationRules() {}

    public static CommitmentAllocationValidator defaultCommitmentAllocationValidator() {
        return new CommitmentAllocationValidator(
                new ArrayList<>(List.of(
                        new CommitmentAllocationCodePrefixRule("ACM"),
                        new CommitmentAllocationVisibleGuardRule(4.8),
                        new CommitmentAllocationLabelLengthRule(120))));
    }
}
