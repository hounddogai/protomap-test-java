package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPurchaseCardQuotaRules {
    private GlobalPurchaseCardQuotaRules() {}

    public static GlobalPurchaseCardQuotaValidator defaultGlobalPurchaseCardQuotaValidator() {
        return new GlobalPurchaseCardQuotaValidator(
                new ArrayList<>(List.of(
                        new GlobalPurchaseCardQuotaReviewerLengthRule(1000),
                        new GlobalPurchaseCardQuotaTenorDaysRangeRule(32, 1000),
                        new GlobalPurchaseCardQuotaAllowedLabelRule(new ArrayList<>(List.of("batched", "default", "capped"))),
                        new GlobalPurchaseCardQuotaRequiredReviewerRule("global purchase card quota needs an entry"))));
    }
}
