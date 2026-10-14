package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDistributionAllocationNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualDistributionAllocationNameLengthRule rule = new ManualDistributionAllocationNameLengthRule(1000);
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
