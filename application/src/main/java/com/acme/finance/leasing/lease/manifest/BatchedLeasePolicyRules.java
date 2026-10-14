package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedLeasePolicyRules {
    private BatchedLeasePolicyRules() {}

    public static BatchedLeasePolicyValidator defaultBatchedLeasePolicyValidator() {
        return new BatchedLeasePolicyValidator(
                new ArrayList<>(List.of(
                        new BatchedLeasePolicyAllowedDescriptionRule(new ArrayList<>(List.of("scheduled", "strict", "batched"))),
                        new BatchedLeasePolicyRequiredCodeRule("batched lease policy needs a value"),
                        new BatchedLeasePolicyRequiredDescriptionRule("batched lease policy needs a value"),
                        new BatchedLeasePolicyTimezoneLengthRule(3600),
                        new BatchedLeasePolicyEndsAtRangeRule(1000, 3600))));
    }
}
