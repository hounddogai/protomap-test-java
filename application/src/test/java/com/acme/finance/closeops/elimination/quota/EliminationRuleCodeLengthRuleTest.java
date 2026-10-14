package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationRuleCodeLengthRule rule = new EliminationRuleCodeLengthRule(3600);
        EliminationRule item = EliminationRules.newEliminationRule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
