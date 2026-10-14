package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptTierRules {
    private ReceiptTierRules() {}

    public static ReceiptTierValidator defaultReceiptTierValidator() {
        return new ReceiptTierValidator(
                new ArrayList<>(List.of(
                        new ReceiptTierAllowedLabelRule(new ArrayList<>(List.of("pending", "adaptive"))),
                        new ReceiptTierRequiredLabelRule("receipt tier needs an entry"),
                        new ReceiptTierLabelLengthRule(255),
                        new ReceiptTierAttemptsRangeRule(16, 80),
                        new ReceiptTierRequiredNotesRule("receipt tier needs a value"))));
    }
}
