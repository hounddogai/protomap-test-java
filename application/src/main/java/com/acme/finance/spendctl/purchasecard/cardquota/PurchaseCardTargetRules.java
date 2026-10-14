package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardTargetRules {
    private PurchaseCardTargetRules() {}

    public static PurchaseCardTargetValidator defaultPurchaseCardTargetValidator() {
        return new PurchaseCardTargetValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardTargetRequiredOwnerIdRule("purchase card target needs an entry"),
                        new PurchaseCardTargetRequiredRegionRule("purchase card target needs this field"),
                        new PurchaseCardTargetCodeLengthRule(86400))));
    }
}
