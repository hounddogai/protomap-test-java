package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceManifestCodeLengthRule rule = new VarianceManifestCodeLengthRule(255);
        VarianceManifest item = VarianceManifests.newVarianceManifest("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
