package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class BatchedReconciliationCycleRules {
    private BatchedReconciliationCycleRules() {}

    public static BatchedReconciliationCycleValidator defaultBatchedReconciliationCycleValidator() {
        return new BatchedReconciliationCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedReconciliationCycleCodePrefixRule("X"),
                        new BatchedReconciliationCycleCounterpartyLengthRule(3600),
                        new BatchedReconciliationCycleAllowedCodeRule(new ArrayList<>()),
                        new BatchedReconciliationCycleCodeLengthRule(3600),
                        new BatchedReconciliationCycleSegmentLengthRule(80),
                        new BatchedReconciliationCycleRequiredCodeRule("batched reconciliation cycle needs this field"))));
    }
}
