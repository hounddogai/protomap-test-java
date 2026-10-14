package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationTierRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        EliminationTierRequiredUnitRule rule = new EliminationTierRequiredUnitRule("elimination tier needs an entry");
        EliminationTier item = EliminationTiers.newEliminationTier("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
