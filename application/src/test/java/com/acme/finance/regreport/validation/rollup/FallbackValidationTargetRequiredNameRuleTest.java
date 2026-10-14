package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackValidationTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackValidationTargetRequiredNameRule rule = new FallbackValidationTargetRequiredNameRule("fallback validation target needs a value");
        FallbackValidationTarget item = FallbackValidationTargets.newFallbackValidationTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
