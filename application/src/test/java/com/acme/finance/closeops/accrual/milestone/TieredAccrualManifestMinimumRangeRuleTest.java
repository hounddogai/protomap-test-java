package com.acme.finance.closeops.accrual.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAccrualManifestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TieredAccrualManifestMinimumRangeRule rule = new TieredAccrualManifestMinimumRangeRule(9.9, 3382.1);
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("x", "y");
        item.setMinimum(3383.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
