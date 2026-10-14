package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyEliminationTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyEliminationTierRequiredCodeRule rule = new LegacyEliminationTierRequiredCodeRule("legacy elimination tier needs an entry");
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
