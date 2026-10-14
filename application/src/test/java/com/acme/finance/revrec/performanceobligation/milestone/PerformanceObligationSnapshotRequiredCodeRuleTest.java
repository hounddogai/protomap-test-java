package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PerformanceObligationSnapshotRequiredCodeRule rule = new PerformanceObligationSnapshotRequiredCodeRule("performance obligation snapshot needs an entry");
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
