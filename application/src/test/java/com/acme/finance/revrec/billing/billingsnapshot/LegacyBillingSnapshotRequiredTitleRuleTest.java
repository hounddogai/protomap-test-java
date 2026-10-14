package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyBillingSnapshotRequiredTitleRule rule = new LegacyBillingSnapshotRequiredTitleRule("legacy billing snapshot needs this field");
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
