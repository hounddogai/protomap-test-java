package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveCreditLineMappingRequiredCodeRule rule = new AdaptiveCreditLineMappingRequiredCodeRule("adaptive credit line mapping needs a value");
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
