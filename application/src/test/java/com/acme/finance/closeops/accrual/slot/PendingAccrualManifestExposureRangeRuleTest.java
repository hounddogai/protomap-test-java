package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAccrualManifestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        PendingAccrualManifestExposureRangeRule rule = new PendingAccrualManifestExposureRangeRule(2.9, 2537.5);
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("x", "y");
        item.setExposure(2539.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
