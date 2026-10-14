package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ConsolidationAllocationRequiredCodeRule rule = new ConsolidationAllocationRequiredCodeRule("consolidation allocation needs an entry");
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
