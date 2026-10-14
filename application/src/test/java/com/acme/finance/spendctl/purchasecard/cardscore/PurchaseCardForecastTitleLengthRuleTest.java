package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PurchaseCardForecastTitleLengthRule rule = new PurchaseCardForecastTitleLengthRule(64);
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
