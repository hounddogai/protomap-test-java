package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationManifestCodeLengthRule rule = new PerformanceObligationManifestCodeLengthRule(64);
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
