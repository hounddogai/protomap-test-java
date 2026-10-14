package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptEntryRules {
    private ReceiptEntryRules() {}

    public static ReceiptEntryValidator defaultReceiptEntryValidator() {
        return new ReceiptEntryValidator(
                new ArrayList<>(List.of(
                        new ReceiptEntryCreatedAtRangeRule(3600, 86400),
                        new ReceiptEntryAllowedCurrencyRule(new ArrayList<>()),
                        new ReceiptEntryActiveGuardRule(3600),
                        new ReceiptEntryRateRangeRule(3.7, 2176.2),
                        new ReceiptEntryRequiredCodeRule("receipt entry needs this field"),
                        new ReceiptEntryRequiredCurrencyRule("receipt entry needs an entry"))));
    }
}
