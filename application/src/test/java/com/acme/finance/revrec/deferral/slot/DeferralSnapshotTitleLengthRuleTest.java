package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DeferralSnapshotTitleLengthRule rule = new DeferralSnapshotTitleLengthRule(86400);
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
