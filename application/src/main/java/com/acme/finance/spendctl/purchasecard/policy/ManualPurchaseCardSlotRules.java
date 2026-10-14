package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public final class ManualPurchaseCardSlotRules {
    private ManualPurchaseCardSlotRules() {}

    public static ManualPurchaseCardSlotValidator defaultManualPurchaseCardSlotValidator() {
        return new ManualPurchaseCardSlotValidator(
                new ArrayList<>(List.of(
                        new ManualPurchaseCardSlotRequiredCodeRule("manual purchase card slot needs a value"),
                        new ManualPurchaseCardSlotRequiredEntityCodeRule("manual purchase card slot needs a value"),
                        new ManualPurchaseCardSlotRateRangeRule(7.5, 1982.7))));
    }
}
