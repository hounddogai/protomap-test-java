package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastAgreementMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ForecastAgreementMinimumRangeRule rule = new ForecastAgreementMinimumRangeRule(6.9, 268.2);
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("x", "y");
        item.setMinimum(269.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
