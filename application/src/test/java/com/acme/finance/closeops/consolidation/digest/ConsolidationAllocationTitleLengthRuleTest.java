package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ConsolidationAllocationTitleLengthRule rule = new ConsolidationAllocationTitleLengthRule(86400);
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
