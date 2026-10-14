package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionSnapshotCodeLengthRule rule = new DistributionSnapshotCodeLengthRule(32);
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
