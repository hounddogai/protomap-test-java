package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingForecastApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PendingFilingForecastApprovalLimitRangeRule rule = new PendingFilingForecastApprovalLimitRangeRule(9.0, 2695.3);
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("x", "y");
        item.setApprovalLimit(2696.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
