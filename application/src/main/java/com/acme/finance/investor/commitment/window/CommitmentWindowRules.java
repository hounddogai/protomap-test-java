package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentWindowRules {
    private CommitmentWindowRules() {}

    public static CommitmentWindowValidator defaultCommitmentWindowValidator() {
        return new CommitmentWindowValidator(
                new ArrayList<>(List.of(
                        new CommitmentWindowRequiredChecksumRule("commitment window needs this field"),
                        new CommitmentWindowCodePrefixRule("REF"),
                        new CommitmentWindowPinnedGuardRule(6.8),
                        new CommitmentWindowCodeLengthRule(1000),
                        new CommitmentWindowRequiredCodeRule("commitment window needs this field"))));
    }
}
