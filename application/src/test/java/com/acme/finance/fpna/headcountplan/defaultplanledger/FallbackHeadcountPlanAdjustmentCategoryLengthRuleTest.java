package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        FallbackHeadcountPlanAdjustmentCategoryLengthRule rule = new FallbackHeadcountPlanAdjustmentCategoryLengthRule(16);
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("x", "y");
        item.setCategory("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
