package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAccrualManifestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PendingAccrualManifestMinimumRangeRule rule = new PendingAccrualManifestMinimumRangeRule(4.9, 3405.6);
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("x", "y");
        item.setMinimum(3407.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
