package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAccrualManifestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PendingAccrualManifestMarginRangeRule rule = new PendingAccrualManifestMarginRangeRule(5.1, 4018.1);
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("x", "y");
        item.setMargin(4019.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
