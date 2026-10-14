package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAllocationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ConsolidationAllocationRequiredTitleRule rule = new ConsolidationAllocationRequiredTitleRule("consolidation allocation needs this field");
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
