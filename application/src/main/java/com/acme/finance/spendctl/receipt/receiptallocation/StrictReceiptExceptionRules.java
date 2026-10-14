package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.ArrayList;
import java.util.List;

public final class StrictReceiptExceptionRules {
    private StrictReceiptExceptionRules() {}

    public static StrictReceiptExceptionValidator defaultStrictReceiptExceptionValidator() {
        return new StrictReceiptExceptionValidator(
                new ArrayList<>(List.of(
                        new StrictReceiptExceptionNameLengthRule(32),
                        new StrictReceiptExceptionRequiredNameRule("strict receipt exception needs an entry"),
                        new StrictReceiptExceptionScoreRangeRule(4.6, 2586.0))));
    }
}
