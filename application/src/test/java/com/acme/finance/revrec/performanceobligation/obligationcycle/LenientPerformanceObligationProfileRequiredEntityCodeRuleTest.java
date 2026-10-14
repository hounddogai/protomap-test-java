package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationProfileRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        LenientPerformanceObligationProfileRequiredEntityCodeRule rule = new LenientPerformanceObligationProfileRequiredEntityCodeRule(
                "lenient performance obligation profile needs an entry");
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
