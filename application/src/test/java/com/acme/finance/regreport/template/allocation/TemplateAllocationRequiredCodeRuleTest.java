package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateAllocationRequiredCodeRule rule = new TemplateAllocationRequiredCodeRule("template allocation needs this field");
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
