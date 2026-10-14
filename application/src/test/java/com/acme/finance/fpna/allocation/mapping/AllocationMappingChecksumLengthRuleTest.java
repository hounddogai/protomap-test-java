package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMappingChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        AllocationMappingChecksumLengthRule rule = new AllocationMappingChecksumLengthRule(80);
        AllocationMapping item = AllocationMappings.newAllocationMapping("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
