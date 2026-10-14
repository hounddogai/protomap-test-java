package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAllocationRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        VarianceAllocationRequiredSegmentRule rule = new VarianceAllocationRequiredSegmentRule("variance allocation needs a value");
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
