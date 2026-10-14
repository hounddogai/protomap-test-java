package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingEliminationDigestTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        RollingEliminationDigestTenorDaysRangeRule rule = new RollingEliminationDigestTenorDaysRangeRule(64, 86400);
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
