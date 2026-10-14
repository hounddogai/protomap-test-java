package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalFilingSnapshotTitleLengthRule rule = new GlobalFilingSnapshotTitleLengthRule(16);
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
