package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentDigestRules {
    private CommitmentDigestRules() {}

    public static CommitmentDigestValidator defaultCommitmentDigestValidator() {
        return new CommitmentDigestValidator(
                new ArrayList<>(List.of(
                        new CommitmentDigestCodePrefixRule("OPS"),
                        new CommitmentDigestRequiredCodeRule("commitment digest needs this field"),
                        new CommitmentDigestCodeLengthRule(120),
                        new CommitmentDigestRequiredTitleRule("commitment digest needs a value"),
                        new CommitmentDigestWindowDaysRangeRule(32, 120))));
    }
}
