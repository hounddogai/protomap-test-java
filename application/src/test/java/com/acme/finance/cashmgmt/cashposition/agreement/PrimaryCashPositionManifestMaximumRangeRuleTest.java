package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PrimaryCashPositionManifestMaximumRangeRule rule = new PrimaryCashPositionManifestMaximumRangeRule(3.0, 1387.5);
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("x", "y");
        item.setMaximum(1389.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
