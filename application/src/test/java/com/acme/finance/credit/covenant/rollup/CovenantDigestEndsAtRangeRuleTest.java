package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantDigestEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CovenantDigestEndsAtRangeRule rule = new CovenantDigestEndsAtRangeRule(16, 120);
        CovenantDigest item = CovenantDigests.newCovenantDigest("x", "y");
        item.setEndsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
