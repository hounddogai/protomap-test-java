package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ConsolidationRuleRequiredLabelRule rule = new ConsolidationRuleRequiredLabelRule("consolidation rule needs an entry");
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
