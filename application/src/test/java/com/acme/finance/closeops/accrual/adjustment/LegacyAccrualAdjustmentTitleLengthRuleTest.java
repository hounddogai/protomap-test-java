package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAccrualAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyAccrualAdjustmentTitleLengthRule rule = new LegacyAccrualAdjustmentTitleLengthRule(120);
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
