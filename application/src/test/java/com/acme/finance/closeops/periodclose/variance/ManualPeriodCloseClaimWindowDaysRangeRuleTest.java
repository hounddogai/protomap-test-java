package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ManualPeriodCloseClaimWindowDaysRangeRule rule = new ManualPeriodCloseClaimWindowDaysRangeRule(16, 255);
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
