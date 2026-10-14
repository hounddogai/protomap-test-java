package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAllocationRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        VarianceAllocationRequiredCountryRule rule = new VarianceAllocationRequiredCountryRule("variance allocation needs an entry");
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
