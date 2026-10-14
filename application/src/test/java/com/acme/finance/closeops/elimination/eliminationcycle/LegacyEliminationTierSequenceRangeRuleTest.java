package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyEliminationTierSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        LegacyEliminationTierSequenceRangeRule rule = new LegacyEliminationTierSequenceRangeRule(1000, 86400);
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
