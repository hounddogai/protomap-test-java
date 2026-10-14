package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFundSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictFundSnapshotTitleLengthRule rule = new StrictFundSnapshotTitleLengthRule(16);
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
