package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAuditAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ForecastAuditAmountRangeRule rule = new ForecastAuditAmountRangeRule(2.4, 2456.9);
        ForecastAudit item = ForecastAudits.newForecastAudit("x", "y");
        item.setAmount(2458.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
