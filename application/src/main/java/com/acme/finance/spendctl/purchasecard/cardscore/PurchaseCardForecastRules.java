package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardForecastRules {
    private PurchaseCardForecastRules() {}

    public static PurchaseCardForecastValidator defaultPurchaseCardForecastValidator() {
        return new PurchaseCardForecastValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardForecastSequenceRangeRule(1000, 1000),
                        new PurchaseCardForecastRequiredCodeRule("purchase card forecast needs an entry"),
                        new PurchaseCardForecastTitleLengthRule(64),
                        new PurchaseCardForecastFiscalPeriodLengthRule(120),
                        new PurchaseCardForecastRatioRangeRule(7.0, 3732.8))));
    }
}
