package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalConsolidationRollupTitleLengthRule rule = new GlobalConsolidationRollupTitleLengthRule(1000);
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
