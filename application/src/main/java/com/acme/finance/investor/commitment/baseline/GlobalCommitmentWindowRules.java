package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCommitmentWindowRules {
    private GlobalCommitmentWindowRules() {}

    public static GlobalCommitmentWindowValidator defaultGlobalCommitmentWindowValidator() {
        return new GlobalCommitmentWindowValidator(
                new ArrayList<>(List.of(
                        new GlobalCommitmentWindowTitleLengthRule(86400),
                        new GlobalCommitmentWindowCodeLengthRule(80),
                        new GlobalCommitmentWindowRequiredTitleRule("global commitment window needs this field"),
                        new GlobalCommitmentWindowExternalRefLengthRule(1000),
                        new GlobalCommitmentWindowCeilingRangeRule(9.6, 4582.5),
                        new GlobalCommitmentWindowLocaleLengthRule(16))));
    }
}
