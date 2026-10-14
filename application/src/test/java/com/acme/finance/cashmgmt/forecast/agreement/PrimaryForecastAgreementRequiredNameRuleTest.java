package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryForecastAgreementRequiredNameRule rule = new PrimaryForecastAgreementRequiredNameRule("primary forecast agreement needs an entry");
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
