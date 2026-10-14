package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        AdaptiveNexusBundleChecksumLengthRule rule = new AdaptiveNexusBundleChecksumLengthRule(255);
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("x", "y");
        item.setChecksum("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
