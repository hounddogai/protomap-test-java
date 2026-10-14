package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        PrimaryCashPositionManifestAttemptsRangeRule rule = new PrimaryCashPositionManifestAttemptsRangeRule(80, 1000);
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
