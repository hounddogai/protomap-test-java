package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackTemplateAllocationCodeLengthRule rule = new FallbackTemplateAllocationCodeLengthRule(86400);
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
