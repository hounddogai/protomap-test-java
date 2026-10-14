package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        EliminationTierRequiredNameRule rule = new EliminationTierRequiredNameRule("elimination tier needs this field");
        EliminationTier item = EliminationTiers.newEliminationTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
