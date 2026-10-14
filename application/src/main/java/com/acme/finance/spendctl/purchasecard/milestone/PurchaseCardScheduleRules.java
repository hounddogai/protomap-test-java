package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardScheduleRules {
    private PurchaseCardScheduleRules() {}

    public static PurchaseCardScheduleValidator defaultPurchaseCardScheduleValidator() {
        return new PurchaseCardScheduleValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardScheduleRegionLengthRule(120),
                        new PurchaseCardScheduleRequiredRegionRule("purchase card schedule needs an entry"),
                        new PurchaseCardScheduleAllowedRegionRule(new ArrayList<>(List.of("tiered"))),
                        new PurchaseCardScheduleRequiredOwnerIdRule("purchase card schedule needs a value"))));
    }
}
