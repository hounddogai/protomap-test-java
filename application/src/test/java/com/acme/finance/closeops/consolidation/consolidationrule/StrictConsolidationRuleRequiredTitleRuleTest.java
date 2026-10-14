package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictConsolidationRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictConsolidationRuleRequiredTitleRule rule = new StrictConsolidationRuleRequiredTitleRule("strict consolidation rule needs a value");
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
