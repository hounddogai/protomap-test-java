package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationDigestDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        EliminationDigestDurationMinutesRangeRule rule = new EliminationDigestDurationMinutesRangeRule(16, 1000);
        EliminationDigest item = EliminationDigests.newEliminationDigest("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
