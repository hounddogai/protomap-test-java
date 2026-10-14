package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingPeriodCloseSnapshotRequiredTitleRule rule = new RollingPeriodCloseSnapshotRequiredTitleRule("rolling period close snapshot needs this field");
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
