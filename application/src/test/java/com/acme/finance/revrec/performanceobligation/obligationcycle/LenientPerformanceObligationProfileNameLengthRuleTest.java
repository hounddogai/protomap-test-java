package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientPerformanceObligationProfileNameLengthRule rule = new LenientPerformanceObligationProfileNameLengthRule(1000);
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
