package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingSnapshotRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        FilingSnapshotRatioRangeRule rule = new FilingSnapshotRatioRangeRule(6.0, 1636.4);
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("x", "y");
        item.setRatio(1637.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
