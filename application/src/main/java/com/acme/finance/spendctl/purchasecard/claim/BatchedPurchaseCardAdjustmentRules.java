package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPurchaseCardAdjustmentRules {
    private BatchedPurchaseCardAdjustmentRules() {}

    public static BatchedPurchaseCardAdjustmentValidator defaultBatchedPurchaseCardAdjustmentValidator() {
        return new BatchedPurchaseCardAdjustmentValidator(
                new ArrayList<>(List.of(
                        new BatchedPurchaseCardAdjustmentRequiredChecksumRule("batched purchase card adjustment needs an entry"),
                        new BatchedPurchaseCardAdjustmentAllowedChecksumRule(new ArrayList<>()),
                        new BatchedPurchaseCardAdjustmentLabelLengthRule(32),
                        new BatchedPurchaseCardAdjustmentChecksumLengthRule(80))));
    }
}
