package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPerformanceObligationEntryUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ManualPerformanceObligationEntryUnitLengthRule rule = new ManualPerformanceObligationEntryUnitLengthRule(120);
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
