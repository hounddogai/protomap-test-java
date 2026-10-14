package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackVarianceManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackVarianceManifestCodeLengthRule rule = new FallbackVarianceManifestCodeLengthRule(32);
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
