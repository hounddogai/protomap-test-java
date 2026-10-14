package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryForecastAgreementNameLengthRule rule = new PrimaryForecastAgreementNameLengthRule(1000);
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
