package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        TieredDeferralSnapshotEntityCodeLengthRule rule = new TieredDeferralSnapshotEntityCodeLengthRule(64);
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
