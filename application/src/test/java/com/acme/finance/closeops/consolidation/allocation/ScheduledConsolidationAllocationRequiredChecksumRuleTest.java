package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ScheduledConsolidationAllocationRequiredChecksumRule rule = new ScheduledConsolidationAllocationRequiredChecksumRule(
                "scheduled consolidation allocation needs a value");
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
