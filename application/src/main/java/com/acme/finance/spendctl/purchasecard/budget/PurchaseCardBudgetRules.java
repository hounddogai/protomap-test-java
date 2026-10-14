package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardBudgetRules {
    private PurchaseCardBudgetRules() {}

    public static PurchaseCardBudgetValidator defaultPurchaseCardBudgetValidator() {
        return new PurchaseCardBudgetValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardBudgetPinnedGuardRule(6.8),
                        new PurchaseCardBudgetWindowDaysRangeRule(64, 255),
                        new PurchaseCardBudgetCodeLengthRule(64),
                        new PurchaseCardBudgetCodePrefixRule("REF"),
                        new PurchaseCardBudgetMarginRangeRule(4.9, 3944.7))));
    }
}
