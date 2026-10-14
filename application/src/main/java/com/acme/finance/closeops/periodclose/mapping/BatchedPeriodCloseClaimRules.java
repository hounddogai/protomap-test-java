package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPeriodCloseClaimRules {
    private BatchedPeriodCloseClaimRules() {}

    public static BatchedPeriodCloseClaimValidator defaultBatchedPeriodCloseClaimValidator() {
        return new BatchedPeriodCloseClaimValidator(
                new ArrayList<>(List.of(
                        new BatchedPeriodCloseClaimRequiredChannelRule("batched period close claim needs a value"),
                        new BatchedPeriodCloseClaimRequiredTitleRule("batched period close claim needs an entry"),
                        new BatchedPeriodCloseClaimAllowedCodeRule(new ArrayList<>(List.of("weighted", "pending", "scheduled"))),
                        new BatchedPeriodCloseClaimChannelLengthRule(16))));
    }
}
