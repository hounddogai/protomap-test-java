package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationRuleRequiredCodeRule rule = new EliminationRuleRequiredCodeRule("elimination rule needs a value");
        EliminationRule item = EliminationRules.newEliminationRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
