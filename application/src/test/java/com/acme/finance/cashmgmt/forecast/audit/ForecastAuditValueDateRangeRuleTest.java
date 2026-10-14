package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAuditValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ForecastAuditValueDateRangeRule rule = new ForecastAuditValueDateRangeRule(16, 120);
        ForecastAudit item = ForecastAudits.newForecastAudit("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
