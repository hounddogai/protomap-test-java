package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        FallbackHeadcountPlanAdjustmentDiscountRangeRule rule = new FallbackHeadcountPlanAdjustmentDiscountRangeRule(5.1, 622.0);
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("x", "y");
        item.setDiscount(623.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
