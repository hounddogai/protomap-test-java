package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationForecastInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ReconciliationForecastInterestRateRangeRule rule = new ReconciliationForecastInterestRateRangeRule(5.8, 143.7);
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("x", "y");
        item.setInterestRate(145.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
