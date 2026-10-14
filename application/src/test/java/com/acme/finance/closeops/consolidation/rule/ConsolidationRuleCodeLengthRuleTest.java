package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ConsolidationRuleCodeLengthRule rule = new ConsolidationRuleCodeLengthRule(80);
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
