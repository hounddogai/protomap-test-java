package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyEliminationRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyEliminationRollupTitleLengthRule rule = new LegacyEliminationRollupTitleLengthRule(1000);
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
