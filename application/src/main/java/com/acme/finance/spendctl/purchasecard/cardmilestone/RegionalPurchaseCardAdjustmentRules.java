package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPurchaseCardAdjustmentRules {
    private RegionalPurchaseCardAdjustmentRules() {}

    public static RegionalPurchaseCardAdjustmentValidator defaultRegionalPurchaseCardAdjustmentValidator() {
        return new RegionalPurchaseCardAdjustmentValidator(
                new ArrayList<>(List.of(
                        new RegionalPurchaseCardAdjustmentSummaryLengthRule(1000),
                        new RegionalPurchaseCardAdjustmentEndsAtRangeRule(120, 120),
                        new RegionalPurchaseCardAdjustmentRequiredLabelRule(
                                "regional purchase card adjustment needs this field"),
                        new RegionalPurchaseCardAdjustmentSequenceRangeRule(3600, 3600))));
    }
}
