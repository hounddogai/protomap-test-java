package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantClaimCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CovenantClaimCeilingRangeRule rule = new CovenantClaimCeilingRangeRule(3.9, 237.0);
        CovenantClaim item = CovenantClaims.newCovenantClaim("x", "y");
        item.setCeiling(238.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
