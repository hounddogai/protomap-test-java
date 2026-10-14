package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        PrimaryForecastAgreementSummaryLengthRule rule = new PrimaryForecastAgreementSummaryLengthRule(64);
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
