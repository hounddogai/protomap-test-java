package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PerformanceObligationSnapshotRequiredEntityCodeRule rule = new PerformanceObligationSnapshotRequiredEntityCodeRule("performance obligation snapshot needs a value");
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
