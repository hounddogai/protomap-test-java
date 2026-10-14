package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptSummaryRules {
    private ReceiptSummaryRules() {}

    public static ReceiptSummaryValidator defaultReceiptSummaryValidator() {
        return new ReceiptSummaryValidator(
                new ArrayList<>(List.of(
                        new ReceiptSummaryCodeLengthRule(1000),
                        new ReceiptSummaryNameLengthRule(255),
                        new ReceiptSummaryRequiredNameRule("receipt summary needs this field"),
                        new ReceiptSummaryQuantityRangeRule(255, 255),
                        new ReceiptSummaryVisibleGuardRule(64))));
    }
}
