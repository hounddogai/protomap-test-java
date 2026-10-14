package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        FallbackHeadcountPlanAdjustmentSourceLengthRule rule = new FallbackHeadcountPlanAdjustmentSourceLengthRule(86400);
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("x", "y");
        item.setSource("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
