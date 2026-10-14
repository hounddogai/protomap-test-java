package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAccrualAdjustmentFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        LegacyAccrualAdjustmentFxRateRangeRule rule = new LegacyAccrualAdjustmentFxRateRangeRule(8.0, 1388.2);
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("x", "y");
        item.setFxRate(1389.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
