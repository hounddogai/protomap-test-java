package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationTemplateQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AllocationTemplateQuantityRangeRule rule = new AllocationTemplateQuantityRangeRule(120, 255);
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
