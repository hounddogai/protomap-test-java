package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastAgreementCodeLengthRule rule = new ForecastAgreementCodeLengthRule(120);
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
