package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardDigestRules {
    private PurchaseCardDigestRules() {}

    public static PurchaseCardDigestValidator defaultPurchaseCardDigestValidator() {
        return new PurchaseCardDigestValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardDigestCodeLengthRule(120),
                        new PurchaseCardDigestCeilingRangeRule(8.1, 3780.9),
                        new PurchaseCardDigestRequiredExternalRefRule("purchase card digest needs a value"),
                        new PurchaseCardDigestCapacityRangeRule(16, 80))));
    }
}
