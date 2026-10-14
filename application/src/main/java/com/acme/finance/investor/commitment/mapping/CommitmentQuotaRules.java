package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentQuotaRules {
    private CommitmentQuotaRules() {}

    public static CommitmentQuotaValidator defaultCommitmentQuotaValidator() {
        return new CommitmentQuotaValidator(
                new ArrayList<>(List.of(
                        new CommitmentQuotaAllowedCodeRule(new ArrayList<>(List.of("adaptive", "scheduled"))),
                        new CommitmentQuotaThresholdRangeRule(8.0, 2528.2),
                        new CommitmentQuotaCodePrefixRule("REF"))));
    }
}
