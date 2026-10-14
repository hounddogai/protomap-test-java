package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPerformanceObligationEntryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualPerformanceObligationEntryRequiredLabelRule rule = new ManualPerformanceObligationEntryRequiredLabelRule(
                "manual performance obligation entry needs an entry");
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
