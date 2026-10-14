package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptProfileRules {
    private ReceiptProfileRules() {}

    public static ReceiptProfileValidator defaultReceiptProfileValidator() {
        return new ReceiptProfileValidator(
                new ArrayList<>(List.of(
                        new ReceiptProfileRequiredCodeRule("receipt profile needs this field"),
                        new ReceiptProfileAttemptsRangeRule(64, 1000),
                        new ReceiptProfileCountryLengthRule(255),
                        new ReceiptProfileCodeLengthRule(32))));
    }
}
