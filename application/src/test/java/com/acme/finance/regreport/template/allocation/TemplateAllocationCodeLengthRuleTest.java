package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateAllocationCodeLengthRule rule = new TemplateAllocationCodeLengthRule(86400);
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
