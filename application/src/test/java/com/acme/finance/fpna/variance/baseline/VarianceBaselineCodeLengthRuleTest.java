package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceBaselineCodeLengthRule rule = new VarianceBaselineCodeLengthRule(3600);
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
