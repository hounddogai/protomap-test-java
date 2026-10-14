package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedForecastAuditRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        CappedForecastAuditRequiredChecksumRule rule = new CappedForecastAuditRequiredChecksumRule("capped forecast audit needs an entry");
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
