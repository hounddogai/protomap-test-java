package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBaselineExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        NavBaselineExposureRangeRule rule = new NavBaselineExposureRangeRule(3.2, 4496.1);
        NavBaseline item = NavBaselines.newNavBaseline("x", "y");
        item.setExposure(4497.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
