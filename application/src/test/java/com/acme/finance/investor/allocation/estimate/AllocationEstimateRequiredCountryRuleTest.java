package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationEstimateRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        AllocationEstimateRequiredCountryRule rule = new AllocationEstimateRequiredCountryRule("allocation estimate needs a value");
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
