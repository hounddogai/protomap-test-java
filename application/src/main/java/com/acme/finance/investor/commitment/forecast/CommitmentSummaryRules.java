package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentSummaryRules {
    private CommitmentSummaryRules() {}

    public static CommitmentSummaryValidator defaultCommitmentSummaryValidator() {
        return new CommitmentSummaryValidator(
                new ArrayList<>(List.of(
                        new CommitmentSummaryAllowedEntityCodeRule(new ArrayList<>(List.of("regional", "scheduled"))),
                        new CommitmentSummaryCodePrefixRule("OPS"),
                        new CommitmentSummaryRequiredEntityCodeRule("commitment summary needs this field"),
                        new CommitmentSummaryRequiredLocaleRule("commitment summary needs a value"))));
    }
}
