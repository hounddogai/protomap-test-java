package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPurchaseCardAssignmentRules {
    private BatchedPurchaseCardAssignmentRules() {}

    public static BatchedPurchaseCardAssignmentValidator defaultBatchedPurchaseCardAssignmentValidator() {
        return new BatchedPurchaseCardAssignmentValidator(
                new ArrayList<>(List.of(
                        new BatchedPurchaseCardAssignmentAllowedCodeRule(
                                new ArrayList<>(List.of("pending", "tiered", "strict"))),
                        new BatchedPurchaseCardAssignmentLimitRangeRule(32, 120),
                        new BatchedPurchaseCardAssignmentCodeLengthRule(3600),
                        new BatchedPurchaseCardAssignmentContactEmailLengthRule(255),
                        new BatchedPurchaseCardAssignmentValueDateRangeRule(32, 80),
                        new BatchedPurchaseCardAssignmentRequiredCodeRule("batched purchase card assignment needs this field"))));
    }
}
