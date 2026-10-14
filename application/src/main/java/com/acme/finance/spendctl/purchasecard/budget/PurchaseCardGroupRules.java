package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardGroupRules {
    private PurchaseCardGroupRules() {}

    public static PurchaseCardGroupValidator defaultPurchaseCardGroupValidator() {
        return new PurchaseCardGroupValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardGroupRequiredCostCenterRule("purchase card group needs a value"),
                        new PurchaseCardGroupFloorValueRangeRule(9.5, 657.9),
                        new PurchaseCardGroupPhoneLengthRule(255),
                        new PurchaseCardGroupCostCenterLengthRule(1000))));
    }
}
