package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationManifestBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ReconciliationManifestBookingDateRangeRule rule = new ReconciliationManifestBookingDateRangeRule(80, 255);
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
