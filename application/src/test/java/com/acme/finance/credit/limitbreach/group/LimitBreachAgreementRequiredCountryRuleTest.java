package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachAgreementRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        LimitBreachAgreementRequiredCountryRule rule = new LimitBreachAgreementRequiredCountryRule("limit breach agreement needs an entry");
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
