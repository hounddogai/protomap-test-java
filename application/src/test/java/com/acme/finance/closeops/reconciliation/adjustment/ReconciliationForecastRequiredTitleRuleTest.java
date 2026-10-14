package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReconciliationForecastRequiredTitleRule rule = new ReconciliationForecastRequiredTitleRule("reconciliation forecast needs an entry");
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
