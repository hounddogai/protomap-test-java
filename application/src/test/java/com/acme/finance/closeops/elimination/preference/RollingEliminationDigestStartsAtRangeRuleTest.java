package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingEliminationDigestStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        RollingEliminationDigestStartsAtRangeRule rule = new RollingEliminationDigestStartsAtRangeRule(32, 86400);
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
