package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMappingFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AllocationMappingFiscalPeriodLengthRule rule = new AllocationMappingFiscalPeriodLengthRule(1000);
        AllocationMapping item = AllocationMappings.newAllocationMapping("x", "y");
        item.setFiscalPeriod("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
