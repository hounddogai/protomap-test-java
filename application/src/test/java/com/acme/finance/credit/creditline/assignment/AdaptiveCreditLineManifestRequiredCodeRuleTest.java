package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveCreditLineManifestRequiredCodeRule rule = new AdaptiveCreditLineManifestRequiredCodeRule("adaptive credit line manifest needs an entry");
        AdaptiveCreditLineManifest item = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
