package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardForecastRequiredCodeRule rule = new PurchaseCardForecastRequiredCodeRule("purchase card forecast needs a value");
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
