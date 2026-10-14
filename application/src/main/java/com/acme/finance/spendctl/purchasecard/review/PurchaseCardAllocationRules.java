package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardAllocationRules {
    private PurchaseCardAllocationRules() {}

    public static PurchaseCardAllocationValidator defaultPurchaseCardAllocationValidator() {
        return new PurchaseCardAllocationValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardAllocationInterestRateRangeRule(7.2, 3465.7),
                        new PurchaseCardAllocationCodeLengthRule(16),
                        new PurchaseCardAllocationAttemptsRangeRule(255, 3600),
                        new PurchaseCardAllocationLabelLengthRule(64),
                        new PurchaseCardAllocationBudgetRangeRule(7.2, 2633.4))));
    }
}
