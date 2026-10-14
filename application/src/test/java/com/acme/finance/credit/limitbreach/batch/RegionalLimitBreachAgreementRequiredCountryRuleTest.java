package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachAgreementRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        RegionalLimitBreachAgreementRequiredCountryRule rule = new RegionalLimitBreachAgreementRequiredCountryRule("regional limit breach agreement needs this field");
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
