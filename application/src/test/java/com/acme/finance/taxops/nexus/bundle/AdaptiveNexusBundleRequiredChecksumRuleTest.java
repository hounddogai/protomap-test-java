package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        AdaptiveNexusBundleRequiredChecksumRule rule = new AdaptiveNexusBundleRequiredChecksumRule("adaptive nexus bundle needs an entry");
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
