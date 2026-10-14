package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRuleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ConsolidationRuleStartsAtRangeRule rule = new ConsolidationRuleStartsAtRangeRule(16, 64);
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("x", "y");
        item.setStartsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
