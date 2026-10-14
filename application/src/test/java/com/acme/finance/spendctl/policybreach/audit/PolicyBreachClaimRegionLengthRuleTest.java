package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachClaimRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PolicyBreachClaimRegionLengthRule rule = new PolicyBreachClaimRegionLengthRule(32);
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
