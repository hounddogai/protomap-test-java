package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        AllocationVarianceRequiredLocaleRule rule = new AllocationVarianceRequiredLocaleRule("allocation variance needs this field");
        AllocationVariance item = AllocationVariances.newAllocationVariance("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
