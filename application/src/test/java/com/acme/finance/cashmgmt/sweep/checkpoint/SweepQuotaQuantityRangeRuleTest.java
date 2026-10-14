package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepQuotaQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        SweepQuotaQuantityRangeRule rule = new SweepQuotaQuantityRangeRule(64, 3600);
        SweepQuota item = SweepQuotas.newSweepQuota("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
