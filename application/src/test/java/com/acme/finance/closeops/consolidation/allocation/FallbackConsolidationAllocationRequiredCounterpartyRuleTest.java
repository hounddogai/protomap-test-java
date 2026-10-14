package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationAllocationRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        FallbackConsolidationAllocationRequiredCounterpartyRule rule = new FallbackConsolidationAllocationRequiredCounterpartyRule(
                "fallback consolidation allocation needs a value");
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
