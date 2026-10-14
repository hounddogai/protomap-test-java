package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public final class BatchedEliminationPolicyRules {
    private BatchedEliminationPolicyRules() {}

    public static BatchedEliminationPolicyValidator defaultBatchedEliminationPolicyValidator() {
        return new BatchedEliminationPolicyValidator(
                new ArrayList<>(List.of(
                        new BatchedEliminationPolicyRequiredEntityCodeRule("batched elimination policy needs a value"),
                        new BatchedEliminationPolicyCodePrefixRule("ACM"),
                        new BatchedEliminationPolicyCodeLengthRule(1000),
                        new BatchedEliminationPolicyRequiredLabelRule("batched elimination policy needs an entry"),
                        new BatchedEliminationPolicyEntityCodeLengthRule(255),
                        new BatchedEliminationPolicyScoreRangeRule(8.5, 2760.0))));
    }
}
