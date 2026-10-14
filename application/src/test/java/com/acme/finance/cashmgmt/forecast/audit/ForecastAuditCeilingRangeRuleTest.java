package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAuditCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ForecastAuditCeilingRangeRule rule = new ForecastAuditCeilingRangeRule(1.2, 4043.7);
        ForecastAudit item = ForecastAudits.newForecastAudit("x", "y");
        item.setCeiling(4045.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
