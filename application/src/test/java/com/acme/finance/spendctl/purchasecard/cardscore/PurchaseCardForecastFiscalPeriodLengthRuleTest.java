package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardForecastFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        PurchaseCardForecastFiscalPeriodLengthRule rule = new PurchaseCardForecastFiscalPeriodLengthRule(120);
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("x", "y");
        item.setFiscalPeriod("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
