package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAgreementStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ForecastAgreementStartsAtRangeRule rule = new ForecastAgreementStartsAtRangeRule(32, 86400);
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
