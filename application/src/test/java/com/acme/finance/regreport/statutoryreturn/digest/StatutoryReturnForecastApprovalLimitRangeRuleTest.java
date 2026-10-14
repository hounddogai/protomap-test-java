package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        StatutoryReturnForecastApprovalLimitRangeRule rule = new StatutoryReturnForecastApprovalLimitRangeRule(4.8, 1352.6);
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("x", "y");
        item.setApprovalLimit(1354.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
