package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        PrimaryCreditLineWindowExpiresAtRangeRule rule = new PrimaryCreditLineWindowExpiresAtRangeRule(64, 80);
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
