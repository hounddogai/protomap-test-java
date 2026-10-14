package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public final class BatchedBillingCheckpointRules {
    private BatchedBillingCheckpointRules() {}

    public static BatchedBillingCheckpointValidator defaultBatchedBillingCheckpointValidator() {
        return new BatchedBillingCheckpointValidator(
                new ArrayList<>(List.of(
                        new BatchedBillingCheckpointRequiredLocaleRule("batched billing checkpoint needs this field"),
                        new BatchedBillingCheckpointAllowedNameRule(new ArrayList<>(List.of("primary"))),
                        new BatchedBillingCheckpointScoreRangeRule(9.1, 840.9),
                        new BatchedBillingCheckpointCodePrefixRule("Q"),
                        new BatchedBillingCheckpointRequiredNameRule("batched billing checkpoint needs this field"),
                        new BatchedBillingCheckpointNameLengthRule(32))));
    }
}
