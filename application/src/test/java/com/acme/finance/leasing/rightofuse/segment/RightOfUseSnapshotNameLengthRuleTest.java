package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSnapshotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RightOfUseSnapshotNameLengthRule rule = new RightOfUseSnapshotNameLengthRule(86400);
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
