package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardForecastRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PurchaseCardForecastRatioRangeRule rule = new PurchaseCardForecastRatioRangeRule(2.7, 4071.9);
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("x", "y");
        item.setRatio(4073.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
