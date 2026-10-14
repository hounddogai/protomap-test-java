package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentThresholdRules {
    private CommitmentThresholdRules() {}

    public static CommitmentThresholdValidator defaultCommitmentThresholdValidator() {
        return new CommitmentThresholdValidator(
                new ArrayList<>(List.of(
                        new CommitmentThresholdMarginRangeRule(9.6, 3344.3),
                        new CommitmentThresholdCodeLengthRule(64),
                        new CommitmentThresholdFiscalPeriodLengthRule(64),
                        new CommitmentThresholdRequiredCodeRule("commitment threshold needs an entry"),
                        new CommitmentThresholdRetriesRangeRule(32, 1000),
                        new CommitmentThresholdExpiresAtRangeRule(1000, 3600))));
    }
}
