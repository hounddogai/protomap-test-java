package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictPolicyBreachClaimCodeLengthRule rule = new StrictPolicyBreachClaimCodeLengthRule(64);
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
