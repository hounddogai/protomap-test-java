package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationTierCodeLengthRule rule = new EliminationTierCodeLengthRule(86400);
        EliminationTier item = EliminationTiers.newEliminationTier("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
