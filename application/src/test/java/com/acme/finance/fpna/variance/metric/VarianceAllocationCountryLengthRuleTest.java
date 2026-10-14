package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAllocationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        VarianceAllocationCountryLengthRule rule = new VarianceAllocationCountryLengthRule(1000);
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
