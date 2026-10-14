package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAllocationSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        StandalonePriceAllocationSummaryLengthRule rule = new StandalonePriceAllocationSummaryLengthRule(3600);
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
