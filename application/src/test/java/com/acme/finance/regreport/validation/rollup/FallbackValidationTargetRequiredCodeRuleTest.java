package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackValidationTargetRequiredCodeRule rule = new FallbackValidationTargetRequiredCodeRule("fallback validation target needs a value");
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
