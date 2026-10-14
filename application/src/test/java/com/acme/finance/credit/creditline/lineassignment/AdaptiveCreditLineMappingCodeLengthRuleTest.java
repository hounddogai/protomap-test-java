package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveCreditLineMappingCodeLengthRule rule = new AdaptiveCreditLineMappingCodeLengthRule(86400);
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
