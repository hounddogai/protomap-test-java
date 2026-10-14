package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingSnapshotCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        FilingSnapshotCeilingRangeRule rule = new FilingSnapshotCeilingRangeRule(2.4, 4296.6);
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("x", "y");
        item.setCeiling(4298.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
