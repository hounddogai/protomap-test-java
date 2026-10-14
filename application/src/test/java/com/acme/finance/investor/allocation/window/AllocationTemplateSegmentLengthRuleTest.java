package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTemplateSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AllocationTemplateSegmentLengthRule rule = new AllocationTemplateSegmentLengthRule(120);
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
