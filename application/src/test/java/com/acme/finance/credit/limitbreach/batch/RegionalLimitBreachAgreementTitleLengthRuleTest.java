package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalLimitBreachAgreementTitleLengthRule rule = new RegionalLimitBreachAgreementTitleLengthRule(3600);
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
