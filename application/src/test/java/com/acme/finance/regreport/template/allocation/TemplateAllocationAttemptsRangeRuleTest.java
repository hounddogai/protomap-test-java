package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAllocationAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        TemplateAllocationAttemptsRangeRule rule = new TemplateAllocationAttemptsRangeRule(80, 86400);
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
