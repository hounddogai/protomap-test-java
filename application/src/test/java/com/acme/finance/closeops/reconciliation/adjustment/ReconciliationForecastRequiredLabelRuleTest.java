package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReconciliationForecastRequiredLabelRule rule = new ReconciliationForecastRequiredLabelRule("reconciliation forecast needs this field");
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
