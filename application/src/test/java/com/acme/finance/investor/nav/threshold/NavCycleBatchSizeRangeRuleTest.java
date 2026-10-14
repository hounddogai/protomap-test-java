package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCycleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NavCycleBatchSizeRangeRule rule = new NavCycleBatchSizeRangeRule(32, 255);
        NavCycle item = NavCycles.newNavCycle("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
