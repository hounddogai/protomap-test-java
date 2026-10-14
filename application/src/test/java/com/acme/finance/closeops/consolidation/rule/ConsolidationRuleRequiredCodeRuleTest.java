package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ConsolidationRuleRequiredCodeRule rule = new ConsolidationRuleRequiredCodeRule("consolidation rule needs an entry");
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
