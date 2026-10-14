package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryForecastAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryForecastAgreementRequiredTitleRule rule = new PrimaryForecastAgreementRequiredTitleRule("primary forecast agreement needs a value");
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
