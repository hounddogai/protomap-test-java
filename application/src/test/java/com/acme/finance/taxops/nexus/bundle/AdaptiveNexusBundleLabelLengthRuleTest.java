package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveNexusBundleLabelLengthRule rule = new AdaptiveNexusBundleLabelLengthRule(120);
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
