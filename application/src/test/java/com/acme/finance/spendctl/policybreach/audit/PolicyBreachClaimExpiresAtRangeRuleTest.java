package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachClaimExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PolicyBreachClaimExpiresAtRangeRule rule = new PolicyBreachClaimExpiresAtRangeRule(255, 86400);
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
