package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardForecastSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PurchaseCardForecastSequenceRangeRule rule = new PurchaseCardForecastSequenceRangeRule(16, 86400);
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
