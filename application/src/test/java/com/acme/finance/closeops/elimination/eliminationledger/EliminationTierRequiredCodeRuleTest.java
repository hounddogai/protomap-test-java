package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationTierRequiredCodeRule rule = new EliminationTierRequiredCodeRule("elimination tier needs this field");
        EliminationTier item = EliminationTiers.newEliminationTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
