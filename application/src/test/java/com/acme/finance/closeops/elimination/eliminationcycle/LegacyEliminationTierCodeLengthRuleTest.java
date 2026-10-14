package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyEliminationTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyEliminationTierCodeLengthRule rule = new LegacyEliminationTierCodeLengthRule(32);
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
