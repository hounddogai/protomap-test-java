package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachClaimGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        PolicyBreachClaimGlAccountLengthRule rule = new PolicyBreachClaimGlAccountLengthRule(1000);
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("x", "y");
        item.setGlAccount("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
