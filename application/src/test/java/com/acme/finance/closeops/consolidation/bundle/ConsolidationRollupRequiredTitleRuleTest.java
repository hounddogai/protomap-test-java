package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationRollupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ConsolidationRollupRequiredTitleRule rule = new ConsolidationRollupRequiredTitleRule("consolidation rollup needs a value");
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
