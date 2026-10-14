package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TemplateAllocationTitleLengthRule rule = new TemplateAllocationTitleLengthRule(255);
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
