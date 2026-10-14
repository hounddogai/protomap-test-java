package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptExceptionRules {
    private ReceiptExceptionRules() {}

    public static ReceiptExceptionValidator defaultReceiptExceptionValidator() {
        return new ReceiptExceptionValidator(
                new ArrayList<>(List.of(
                        new ReceiptExceptionCodeLengthRule(32),
                        new ReceiptExceptionRetriesRangeRule(1000, 86400),
                        new ReceiptExceptionAllowedCodeRule(new ArrayList<>(List.of("lenient", "fallback"))),
                        new ReceiptExceptionRequiredReviewerRule("receipt exception needs this field"))));
    }
}
