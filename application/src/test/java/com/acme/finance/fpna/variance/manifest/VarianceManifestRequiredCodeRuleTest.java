package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceManifestRequiredCodeRule rule = new VarianceManifestRequiredCodeRule("variance manifest needs an entry");
        VarianceManifest item = VarianceManifests.newVarianceManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
