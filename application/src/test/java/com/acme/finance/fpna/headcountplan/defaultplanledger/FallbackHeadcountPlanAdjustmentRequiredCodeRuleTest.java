package com.acme.finance.fpna.headcountplan.defaultplanledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackHeadcountPlanAdjustmentRequiredCodeRule rule = new FallbackHeadcountPlanAdjustmentRequiredCodeRule("fallback headcount plan adjustment needs a value");
        FallbackHeadcountPlanAdjustment item = FallbackHeadcountPlanAdjustments.newFallbackHeadcountPlanAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
