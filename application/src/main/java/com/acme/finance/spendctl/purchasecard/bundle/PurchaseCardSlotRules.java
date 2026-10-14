package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardSlotRules {
    private PurchaseCardSlotRules() {}

    public static PurchaseCardSlotValidator defaultPurchaseCardSlotValidator() {
        return new PurchaseCardSlotValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardSlotAllowedCodeRule(new ArrayList<>(List.of("rolling", "default"))),
                        new PurchaseCardSlotRequiredTitleRule("purchase card slot needs an entry"),
                        new PurchaseCardSlotBookingDateRangeRule(80, 255))));
    }
}
