package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalFilingSnapshotRequiredTitleRule rule = new GlobalFilingSnapshotRequiredTitleRule("global filing snapshot needs this field");
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
