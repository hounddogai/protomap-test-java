package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRuleDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        EliminationRuleDescriptionLengthRule rule = new EliminationRuleDescriptionLengthRule(64);
        EliminationRule item = EliminationRules.newEliminationRule("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
