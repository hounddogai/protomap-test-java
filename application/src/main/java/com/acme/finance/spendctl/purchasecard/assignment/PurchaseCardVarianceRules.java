package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardVarianceRules {
    private PurchaseCardVarianceRules() {}

    public static PurchaseCardVarianceValidator defaultPurchaseCardVarianceValidator() {
        return new PurchaseCardVarianceValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardVarianceStartsAtRangeRule(80, 255),
                        new PurchaseCardVarianceRequiredGlAccountRule("purchase card variance needs this field"),
                        new PurchaseCardVarianceGlAccountLengthRule(86400))));
    }
}
