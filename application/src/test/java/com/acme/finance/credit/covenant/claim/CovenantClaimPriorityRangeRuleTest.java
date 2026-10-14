package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantClaimPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        CovenantClaimPriorityRangeRule rule = new CovenantClaimPriorityRangeRule(32, 1000);
        CovenantClaim item = CovenantClaims.newCovenantClaim("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
