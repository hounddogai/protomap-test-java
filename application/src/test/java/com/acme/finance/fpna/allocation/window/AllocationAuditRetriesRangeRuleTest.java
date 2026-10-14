package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAuditRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AllocationAuditRetriesRangeRule rule = new AllocationAuditRetriesRangeRule(1000, 1000);
        AllocationAudit item = AllocationAudits.newAllocationAudit("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
