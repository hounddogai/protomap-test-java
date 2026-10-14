package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AllocationMappingLabelLengthRule rule = new AllocationMappingLabelLengthRule(86400);
        AllocationMapping item = AllocationMappings.newAllocationMapping("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
