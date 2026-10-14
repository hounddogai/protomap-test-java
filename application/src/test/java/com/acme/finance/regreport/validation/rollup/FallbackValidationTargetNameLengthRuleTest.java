package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackValidationTargetNameLengthRule rule = new FallbackValidationTargetNameLengthRule(86400);
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
