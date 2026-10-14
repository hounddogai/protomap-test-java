package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationAllocationCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        FallbackConsolidationAllocationCounterpartyLengthRule rule = new FallbackConsolidationAllocationCounterpartyLengthRule(255);
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("x", "y");
        item.setCounterparty("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
