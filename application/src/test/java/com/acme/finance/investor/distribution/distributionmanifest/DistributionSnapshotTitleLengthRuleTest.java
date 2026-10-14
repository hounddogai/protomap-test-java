package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DistributionSnapshotTitleLengthRule rule = new DistributionSnapshotTitleLengthRule(32);
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
