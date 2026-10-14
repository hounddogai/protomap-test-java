package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ConsolidationRollupRequiredCodeRule rule = new ConsolidationRollupRequiredCodeRule("consolidation rollup needs this field");
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
