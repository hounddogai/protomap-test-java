package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAccrualWindowEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ManualAccrualWindowEndsAtRangeRule rule = new ManualAccrualWindowEndsAtRangeRule(80, 86400);
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
