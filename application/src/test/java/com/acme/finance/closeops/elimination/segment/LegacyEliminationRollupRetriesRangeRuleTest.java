package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyEliminationRollupRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        LegacyEliminationRollupRetriesRangeRule rule = new LegacyEliminationRollupRetriesRangeRule(64, 80);
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("x", "y");
        item.setRetries(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
