package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptVarianceRules {
    private ReceiptVarianceRules() {}

    public static ReceiptVarianceValidator defaultReceiptVarianceValidator() {
        return new ReceiptVarianceValidator(
                new ArrayList<>(List.of(
                        new ReceiptVarianceRequiredLabelRule("receipt variance needs an entry"),
                        new ReceiptVarianceAllowedLedgerCodeRule(new ArrayList<>()),
                        new ReceiptVarianceRequiredCodeRule("receipt variance needs this field"),
                        new ReceiptVarianceRatioRangeRule(3.3, 4984.1),
                        new ReceiptVarianceCapacityRangeRule(255, 255),
                        new ReceiptVarianceCodeLengthRule(1000))));
    }
}
