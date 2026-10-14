package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantClaimMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        CovenantClaimMaximumRangeRule rule = new CovenantClaimMaximumRangeRule(2.8, 4318.2);
        CovenantClaim item = CovenantClaims.newCovenantClaim("x", "y");
        item.setMaximum(4319.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
