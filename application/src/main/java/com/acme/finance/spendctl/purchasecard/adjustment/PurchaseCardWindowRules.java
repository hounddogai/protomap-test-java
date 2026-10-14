package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardWindowRules {
    private PurchaseCardWindowRules() {}

    public static PurchaseCardWindowValidator defaultPurchaseCardWindowValidator() {
        return new PurchaseCardWindowValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardWindowRequiredTitleRule("purchase card window needs this field"),
                        new PurchaseCardWindowPriorityRangeRule(120, 3600),
                        new PurchaseCardWindowRevisionRangeRule(16, 80),
                        new PurchaseCardWindowVisibleGuardRule(255),
                        new PurchaseCardWindowCodePrefixRule("X"),
                        new PurchaseCardWindowRequiredCodeRule("purchase card window needs this field"))));
    }
}
