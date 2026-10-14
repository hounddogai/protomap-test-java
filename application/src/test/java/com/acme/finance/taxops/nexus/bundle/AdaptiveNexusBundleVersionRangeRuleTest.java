package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        AdaptiveNexusBundleVersionRangeRule rule = new AdaptiveNexusBundleVersionRangeRule(1000, 1000);
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
