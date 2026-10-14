package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalConsolidationRollupRequiredCodeRule rule = new GlobalConsolidationRollupRequiredCodeRule("global consolidation rollup needs a value");
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
