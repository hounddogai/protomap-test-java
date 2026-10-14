package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachClaimRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PolicyBreachClaimRequiredRegionRule rule = new PolicyBreachClaimRequiredRegionRule("policy breach claim needs this field");
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
