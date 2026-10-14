package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptAssignmentRules {
    private ReceiptAssignmentRules() {}

    public static ReceiptAssignmentValidator defaultReceiptAssignmentValidator() {
        return new ReceiptAssignmentValidator(
                new ArrayList<>(List.of(
                        new ReceiptAssignmentWeightRangeRule(8.3, 4473.6),
                        new ReceiptAssignmentRequiredTitleRule("receipt assignment needs an entry"),
                        new ReceiptAssignmentUpdatedAtRangeRule(64, 3600))));
    }
}
