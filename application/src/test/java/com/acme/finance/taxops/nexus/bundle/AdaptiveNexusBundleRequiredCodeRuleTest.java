package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveNexusBundleRequiredCodeRule rule = new AdaptiveNexusBundleRequiredCodeRule("adaptive nexus bundle needs this field");
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
