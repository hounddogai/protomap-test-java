package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledConsolidationAllocationCodeLengthRule rule = new ScheduledConsolidationAllocationCodeLengthRule(86400);
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
