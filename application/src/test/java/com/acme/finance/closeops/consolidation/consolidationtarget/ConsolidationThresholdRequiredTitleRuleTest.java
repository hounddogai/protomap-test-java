package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ConsolidationThresholdRequiredTitleRule rule = new ConsolidationThresholdRequiredTitleRule("consolidation threshold needs a value");
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
