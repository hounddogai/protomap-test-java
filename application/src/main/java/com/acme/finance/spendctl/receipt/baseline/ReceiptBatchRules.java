package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptBatchRules {
    private ReceiptBatchRules() {}

    public static ReceiptBatchValidator defaultReceiptBatchValidator() {
        return new ReceiptBatchValidator(
                new ArrayList<>(List.of(
                        new ReceiptBatchRequiredTimezoneRule("receipt batch needs an entry"),
                        new ReceiptBatchCodeLengthRule(1000),
                        new ReceiptBatchExposureRangeRule(3.5, 513.6))));
    }
}
