package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DistributionSnapshotRequiredTitleRule rule = new DistributionSnapshotRequiredTitleRule("distribution snapshot needs this field");
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
