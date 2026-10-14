package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationManifestSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        PerformanceObligationManifestSourceLengthRule rule = new PerformanceObligationManifestSourceLengthRule(64);
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("x", "y");
        item.setSource("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
