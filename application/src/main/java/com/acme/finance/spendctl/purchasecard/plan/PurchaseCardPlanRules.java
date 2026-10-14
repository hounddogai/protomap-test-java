package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardPlanRules {
    private PurchaseCardPlanRules() {}

    public static PurchaseCardPlanValidator defaultPurchaseCardPlanValidator() {
        return new PurchaseCardPlanValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardPlanRequiredTitleRule("purchase card plan needs an entry"),
                        new PurchaseCardPlanInterestRateRangeRule(5.6, 2356.4),
                        new PurchaseCardPlanRequiredGlAccountRule("purchase card plan needs this field"),
                        new PurchaseCardPlanBookingDateRangeRule(64, 255),
                        new PurchaseCardPlanRequiredCodeRule("purchase card plan needs this field"))));
    }
}
