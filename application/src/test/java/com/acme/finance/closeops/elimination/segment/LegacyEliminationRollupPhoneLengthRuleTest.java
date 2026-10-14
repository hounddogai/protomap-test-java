package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyEliminationRollupPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        LegacyEliminationRollupPhoneLengthRule rule = new LegacyEliminationRollupPhoneLengthRule(120);
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
