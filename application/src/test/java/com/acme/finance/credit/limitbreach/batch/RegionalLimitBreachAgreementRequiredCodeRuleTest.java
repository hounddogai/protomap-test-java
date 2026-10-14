package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalLimitBreachAgreementRequiredCodeRule rule = new RegionalLimitBreachAgreementRequiredCodeRule("regional limit breach agreement needs this field");
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
