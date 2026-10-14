package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        DeferralAdjustmentCostRangeRule rule = new DeferralAdjustmentCostRangeRule(3.9, 1257.0);
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("x", "y");
        item.setCost(1258.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
