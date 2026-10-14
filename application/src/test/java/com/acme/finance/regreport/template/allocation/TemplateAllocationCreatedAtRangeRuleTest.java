package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAllocationCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        TemplateAllocationCreatedAtRangeRule rule = new TemplateAllocationCreatedAtRangeRule(64, 255);
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
