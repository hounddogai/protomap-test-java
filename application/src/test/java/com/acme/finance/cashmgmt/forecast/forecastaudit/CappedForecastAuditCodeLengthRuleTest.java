package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedForecastAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedForecastAuditCodeLengthRule rule = new CappedForecastAuditCodeLengthRule(64);
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
