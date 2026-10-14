package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackValidationTargetCodeLengthRule rule = new FallbackValidationTargetCodeLengthRule(3600);
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
