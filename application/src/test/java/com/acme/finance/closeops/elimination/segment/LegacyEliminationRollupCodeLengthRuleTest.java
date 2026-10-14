package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyEliminationRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyEliminationRollupCodeLengthRule rule = new LegacyEliminationRollupCodeLengthRule(16);
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
