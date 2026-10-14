package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPerformanceObligationEntryRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        ManualPerformanceObligationEntryRequiredUnitRule rule = new ManualPerformanceObligationEntryRequiredUnitRule(
                "manual performance obligation entry needs a value");
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
