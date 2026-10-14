package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptRequestRules {
    private ReceiptRequestRules() {}

    public static ReceiptRequestValidator defaultReceiptRequestValidator() {
        return new ReceiptRequestValidator(
                new ArrayList<>(List.of(
                        new ReceiptRequestScoreRangeRule(5.7, 3973.7),
                        new ReceiptRequestAttemptsRangeRule(120, 120),
                        new ReceiptRequestSourceLengthRule(64),
                        new ReceiptRequestThresholdRangeRule(1.9, 3202.5))));
    }
}
