package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ScheduledConsolidationAllocationMaximumRangeRule rule = new ScheduledConsolidationAllocationMaximumRangeRule(7.2, 928.9);
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("x", "y");
        item.setMaximum(930.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
