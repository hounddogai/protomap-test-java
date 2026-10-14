package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyEliminationTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyEliminationTierNameLengthRule rule = new LegacyEliminationTierNameLengthRule(120);
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
