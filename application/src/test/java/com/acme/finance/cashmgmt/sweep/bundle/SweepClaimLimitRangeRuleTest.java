package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepClaimLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        SweepClaimLimitRangeRule rule = new SweepClaimLimitRangeRule(3600, 86400);
        SweepClaim item = SweepClaims.newSweepClaim("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
