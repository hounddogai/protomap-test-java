package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        GlobalFilingCycleCreatedAtRangeRule rule = new GlobalFilingCycleCreatedAtRangeRule(64, 3600);
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
