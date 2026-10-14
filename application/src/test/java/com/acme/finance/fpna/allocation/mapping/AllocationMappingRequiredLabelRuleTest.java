package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationMappingRequiredLabelRule rule = new AllocationMappingRequiredLabelRule("allocation mapping needs this field");
        AllocationMapping item = AllocationMappings.newAllocationMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
