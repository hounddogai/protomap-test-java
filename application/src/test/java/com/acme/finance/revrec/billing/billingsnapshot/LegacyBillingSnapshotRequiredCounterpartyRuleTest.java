package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LegacyBillingSnapshotRequiredCounterpartyRule rule = new LegacyBillingSnapshotRequiredCounterpartyRule("legacy billing snapshot needs this field");
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
