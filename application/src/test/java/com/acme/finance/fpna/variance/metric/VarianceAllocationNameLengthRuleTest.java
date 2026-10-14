package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAllocationNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VarianceAllocationNameLengthRule rule = new VarianceAllocationNameLengthRule(80);
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
