package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalConsolidationRollupRequiredTitleRule rule = new GlobalConsolidationRollupRequiredTitleRule("global consolidation rollup needs this field");
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
