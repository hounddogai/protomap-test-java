package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedForecastAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedForecastAuditRequiredCodeRule rule = new CappedForecastAuditRequiredCodeRule("capped forecast audit needs this field");
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
