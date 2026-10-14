package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        AllocationVarianceRequiredContactEmailRule rule = new AllocationVarianceRequiredContactEmailRule("allocation variance needs a value");
        AllocationVariance item = AllocationVariances.newAllocationVariance("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
