package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceBaselineRequiredCodeRule rule = new VarianceBaselineRequiredCodeRule("variance baseline needs a value");
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
