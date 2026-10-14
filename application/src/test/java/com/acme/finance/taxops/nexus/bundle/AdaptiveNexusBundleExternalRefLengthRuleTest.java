package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        AdaptiveNexusBundleExternalRefLengthRule rule = new AdaptiveNexusBundleExternalRefLengthRule(1000);
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("x", "y");
        item.setExternalRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
