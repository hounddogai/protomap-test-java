package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public final class PendingReceiptBatchRules {
    private PendingReceiptBatchRules() {}

    public static PendingReceiptBatchValidator defaultPendingReceiptBatchValidator() {
        return new PendingReceiptBatchValidator(
                new ArrayList<>(List.of(
                        new PendingReceiptBatchAllowedCodeRule(new ArrayList<>(List.of("legacy", "global", "batched"))),
                        new PendingReceiptBatchRequiredCodeRule("pending receipt batch needs this field"),
                        new PendingReceiptBatchUpdatedAtRangeRule(64, 1000),
                        new PendingReceiptBatchActiveGuardRule(1000),
                        new PendingReceiptBatchCodeLengthRule(120))));
    }
}
