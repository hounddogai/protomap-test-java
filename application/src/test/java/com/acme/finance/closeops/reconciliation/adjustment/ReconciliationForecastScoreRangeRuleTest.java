package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationForecastScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ReconciliationForecastScoreRangeRule rule = new ReconciliationForecastScoreRangeRule(7.7, 2684.4);
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("x", "y");
        item.setScore(2685.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
