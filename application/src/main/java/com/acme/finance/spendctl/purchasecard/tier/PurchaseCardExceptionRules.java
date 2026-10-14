package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardExceptionRules {
    private PurchaseCardExceptionRules() {}

    public static PurchaseCardExceptionValidator defaultPurchaseCardExceptionValidator() {
        return new PurchaseCardExceptionValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardExceptionMinimumRangeRule(0.7, 1749.6),
                        new PurchaseCardExceptionRequiredCodeRule("purchase card exception needs an entry"),
                        new PurchaseCardExceptionCodeLengthRule(1000),
                        new PurchaseCardExceptionArchivedGuardRule(7.7))));
    }
}
