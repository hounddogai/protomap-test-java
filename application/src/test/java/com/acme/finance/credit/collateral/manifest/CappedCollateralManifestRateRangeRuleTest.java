package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCollateralManifestRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        CappedCollateralManifestRateRangeRule rule = new CappedCollateralManifestRateRangeRule(3.0, 952.2);
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("x", "y");
        item.setRate(953.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
