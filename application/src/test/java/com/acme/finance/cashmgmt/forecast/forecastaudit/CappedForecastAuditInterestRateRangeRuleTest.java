package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedForecastAuditInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CappedForecastAuditInterestRateRangeRule rule = new CappedForecastAuditInterestRateRangeRule(6.9, 2504.7);
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("x", "y");
        item.setInterestRate(2506.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
