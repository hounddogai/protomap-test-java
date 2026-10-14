package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientDistributionManifestCodeLengthRule rule = new LenientDistributionManifestCodeLengthRule(64);
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
