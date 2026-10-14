package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptCycleRules {
    private ReceiptCycleRules() {}

    public static ReceiptCycleValidator defaultReceiptCycleValidator() {
        return new ReceiptCycleValidator(
                new ArrayList<>(List.of(
                        new ReceiptCycleLabelLengthRule(64),
                        new ReceiptCycleMarginRangeRule(7.4, 757.8),
                        new ReceiptCycleVisibleGuardRule(8.8))));
    }
}
