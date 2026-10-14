package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAccrualAdjustmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        LegacyAccrualAdjustmentSummaryLengthRule rule = new LegacyAccrualAdjustmentSummaryLengthRule(255);
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
