package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPurchaseCardProfileRules {
    private SeasonalPurchaseCardProfileRules() {}

    public static SeasonalPurchaseCardProfileValidator defaultSeasonalPurchaseCardProfileValidator() {
        return new SeasonalPurchaseCardProfileValidator(
                new ArrayList<>(List.of(
                        new SeasonalPurchaseCardProfileNameLengthRule(86400),
                        new SeasonalPurchaseCardProfileReviewerLengthRule(16),
                        new SeasonalPurchaseCardProfileRequiredCodeRule("seasonal purchase card profile needs this field"))));
    }
}
