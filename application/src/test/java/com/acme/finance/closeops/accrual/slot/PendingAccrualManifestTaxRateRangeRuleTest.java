package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAccrualManifestTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PendingAccrualManifestTaxRateRangeRule rule = new PendingAccrualManifestTaxRateRangeRule(5.4, 2052.1);
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("x", "y");
        item.setTaxRate(2053.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
