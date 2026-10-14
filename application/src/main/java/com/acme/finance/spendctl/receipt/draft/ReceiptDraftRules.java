package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptDraftRules {
    private ReceiptDraftRules() {}

    public static ReceiptDraftValidator defaultReceiptDraftValidator() {
        return new ReceiptDraftValidator(
                new ArrayList<>(List.of(
                        new ReceiptDraftRequiredCodeRule("receipt draft needs this field"),
                        new ReceiptDraftDiscountRangeRule(3.3, 1827.8),
                        new ReceiptDraftTagsLimitRule(32, new ArrayList<>(List.of("capped", "global", "batched"))))));
    }
}
