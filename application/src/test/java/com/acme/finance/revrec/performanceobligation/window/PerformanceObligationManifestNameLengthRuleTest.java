package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PerformanceObligationManifestNameLengthRule rule = new PerformanceObligationManifestNameLengthRule(86400);
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
