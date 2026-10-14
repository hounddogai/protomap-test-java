package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationAllocationSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ConsolidationAllocationSequenceRangeRule rule = new ConsolidationAllocationSequenceRangeRule(16, 3600);
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
