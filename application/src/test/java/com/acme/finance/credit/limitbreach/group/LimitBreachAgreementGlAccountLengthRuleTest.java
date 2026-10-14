package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachAgreementGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LimitBreachAgreementGlAccountLengthRule rule = new LimitBreachAgreementGlAccountLengthRule(64);
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
