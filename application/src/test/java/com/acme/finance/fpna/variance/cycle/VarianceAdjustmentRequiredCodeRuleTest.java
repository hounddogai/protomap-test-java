package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceAdjustmentRequiredCodeRule rule = new VarianceAdjustmentRequiredCodeRule("variance adjustment needs this field");
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
