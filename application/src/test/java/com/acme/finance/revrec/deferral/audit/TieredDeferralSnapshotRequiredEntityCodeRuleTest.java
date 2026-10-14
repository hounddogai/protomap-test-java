package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        TieredDeferralSnapshotRequiredEntityCodeRule rule = new TieredDeferralSnapshotRequiredEntityCodeRule("tiered deferral snapshot needs an entry");
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
