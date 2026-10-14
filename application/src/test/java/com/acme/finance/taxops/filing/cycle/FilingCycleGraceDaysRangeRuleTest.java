package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingCycleGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        FilingCycleGraceDaysRangeRule rule = new FilingCycleGraceDaysRangeRule(16, 255);
        FilingCycle item = FilingCycles.newFilingCycle("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
