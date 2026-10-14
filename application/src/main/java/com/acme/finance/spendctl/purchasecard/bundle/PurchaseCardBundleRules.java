package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardBundleRules {
    private PurchaseCardBundleRules() {}

    public static PurchaseCardBundleValidator defaultPurchaseCardBundleValidator() {
        return new PurchaseCardBundleValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardBundleRequiredCodeRule("purchase card bundle needs an entry"),
                        new PurchaseCardBundleFloorValueRangeRule(7.5, 493.9),
                        new PurchaseCardBundleRequiredTitleRule("purchase card bundle needs this field"),
                        new PurchaseCardBundleWeightRangeRule(5.9, 3677.9))));
    }
}
