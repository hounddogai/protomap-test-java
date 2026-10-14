package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LimitBreachClaimCodeLengthRule rule = new LimitBreachClaimCodeLengthRule(120);
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
