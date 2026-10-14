package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralSnapshotCodeLengthRule rule = new DeferralSnapshotCodeLengthRule(32);
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
