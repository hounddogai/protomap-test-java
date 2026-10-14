package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        GlobalSweepSnapshotRequiredCategoryRule rule = new GlobalSweepSnapshotRequiredCategoryRule("global sweep snapshot needs an entry");
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
