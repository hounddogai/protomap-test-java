package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationExceptionRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        EliminationExceptionRequiredLabelRule rule = new EliminationExceptionRequiredLabelRule("elimination exception needs an entry");
        EliminationException item = EliminationExceptions.newEliminationException("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
