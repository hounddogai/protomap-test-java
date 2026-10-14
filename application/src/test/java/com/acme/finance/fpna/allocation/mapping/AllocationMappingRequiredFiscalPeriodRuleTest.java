package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMappingRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        AllocationMappingRequiredFiscalPeriodRule rule = new AllocationMappingRequiredFiscalPeriodRule("allocation mapping needs an entry");
        AllocationMapping item = AllocationMappings.newAllocationMapping("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
