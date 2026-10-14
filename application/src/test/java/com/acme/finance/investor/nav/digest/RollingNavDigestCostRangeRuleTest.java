package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNavDigestCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RollingNavDigestCostRangeRule rule = new RollingNavDigestCostRangeRule(9.9, 370.8);
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("x", "y");
        item.setCost(372.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
