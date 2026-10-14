package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentVarianceRules {
    private CommitmentVarianceRules() {}

    public static CommitmentVarianceValidator defaultCommitmentVarianceValidator() {
        return new CommitmentVarianceValidator(
                new ArrayList<>(List.of(
                        new CommitmentVarianceCodePrefixRule("OPS"),
                        new CommitmentVarianceCodeLengthRule(1000),
                        new CommitmentVarianceRequiredCodeRule("commitment variance needs an entry"))));
    }
}
